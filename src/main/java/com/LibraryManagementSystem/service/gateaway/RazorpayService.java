package com.LibraryManagementSystem.service.gateaway;

import com.LibraryManagementSystem.domain.PaymentType;
import com.LibraryManagementSystem.model.Payment;
import com.LibraryManagementSystem.model.SubscriptionPlan;
import com.LibraryManagementSystem.model.User;
import com.LibraryManagementSystem.service.SubscriptionPlanService;
import com.LibraryManagementSystem.service.response.PaymentLinkResponse;
import com.razorpay.PaymentLink;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RazorpayService {

    private final SubscriptionPlanService subscriptionPlanService;

    @Value("${razorpay.key.id : }")
    private String razorpayKeyId;

    @Value("${razorpay.key.secret: }")
    private String razorpayKeySecret;

    @Value("${razorpay.callback.base-url:http://localhost:5173}")
    private String callbackBaseUrl;

    public PaymentLinkResponse createPaymentLink(User user, Payment payment){
        try {
            RazorpayClient razorpayClient = new RazorpayClient(razorpayKeyId,razorpayKeySecret);
            Long amountInPaisa = payment.getAmount()*(new java.math.BigDecimal("100")).intValue();
            JSONObject paymentLinkRequest = new JSONObject();
            paymentLinkRequest.put("amount",amountInPaisa);
            paymentLinkRequest.put("currency","INR");
            paymentLinkRequest.put("description",payment.getDescription());


            JSONObject customer = new JSONObject();
            customer.put("name",user.getFullName());
            customer.put("email",user.getEmail());
            if (user.getPhoneNumber() != null){
                customer.put("contact",user.getPhoneNumber());
            }

            paymentLinkRequest.put("customer",customer);


            JSONObject notify = new JSONObject();
            notify.put("email",true);
            notify.put("sms",user.getPhoneNumber()!=null);
            paymentLinkRequest.put("notify",notify);
            paymentLinkRequest.put("reminder_enable",true);


            String  successUrl =  callbackBaseUrl + "/payment-success" + payment.getId();

            paymentLinkRequest.put("callback_url",successUrl);
            paymentLinkRequest.put("callback_meathod","get");

            JSONObject notes = new JSONObject();
            notes.put("user_Id",user.getId());
            notes.put("payment-id",payment.getId());

            if (payment.getPaymentType() == PaymentType.MEMBERSHIP){
                notes.put("subscriptionId",payment.getSubscription());
                notes.put("plan",payment.getSubscription().getPlan().getPlanCode());
                notes.put("type",PaymentType.MEMBERSHIP);
            } else if (payment.getPaymentType() == PaymentType.FINE) {
              // notes.put("fine_id",payment.getFine().getId());
               notes.put("type",PaymentType.FINE);


            }
            paymentLinkRequest.put("notes",notes);

            PaymentLink paymentLink  = razorpayClient.paymentLink.create(paymentLinkRequest);

            String paymentUrl = paymentLink.get("short-url");
            String  paymentLinkId = paymentLink.get("id");

            PaymentLinkResponse paymentLinkResponse = new PaymentLinkResponse();
            paymentLinkResponse.setPayment_link_id(paymentLinkId);
            paymentLinkResponse.setPayment_link_url(paymentUrl);

            return paymentLinkResponse;

        } catch (RazorpayException e) {
            throw new RuntimeException(e);
        }
    }


    public JSONObject fetchPaymentDetails(String paymentId) throws Exception{
        try {
            RazorpayClient razorpayClient =  new RazorpayClient(razorpayKeyId,razorpayKeySecret);
            com.razorpay.Payment payment  = razorpayClient.payments.fetch(paymentId);
            return payment.toJson();
        } catch (RazorpayException e) {
            throw new Exception("Failed to fetch payment Details :  " + e.getMessage(),e);
        }
    }

    public boolean isValidPayment(String paymentId){
        try {
           JSONObject paymentDetails = fetchPaymentDetails(paymentId);
           String status = paymentDetails.optString("status");
           long amount = paymentDetails.optLong("amount");
           long amountInRuppess = amount/100;

           JSONObject notes = paymentDetails.getJSONObject("notes");
           String paymentType = notes.optString("type");

           if (!"captured".equalsIgnoreCase(status)){
               return  false;
           }


           if (paymentType.equals(PaymentType.MEMBERSHIP.toString())){
               String planCode = notes.optString("plan");
               SubscriptionPlan subscriptionPlan =
                       subscriptionPlanService.getSubscriptionByPlanCode(planCode);
               return amountInRuppess == subscriptionPlan.getPrice();
           } else if (paymentType.equals(PaymentType.FINE.toString())) {
               Long fineId = notes.getLong("fine_id");

           }
           return false;

        } catch (Exception e) {
            return false;
        }

    }


}
