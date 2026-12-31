package com.LibraryManagementSystem.mapper;

import com.LibraryManagementSystem.dto.SubscriptionDto;
import com.LibraryManagementSystem.exception.SubscriptionException;
import com.LibraryManagementSystem.model.Subscription;
import com.LibraryManagementSystem.model.SubscriptionPlan;
import com.LibraryManagementSystem.model.User;
import com.LibraryManagementSystem.repositary.SubscriptionPlanRepositary;
import com.LibraryManagementSystem.repositary.UserRepositary;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class SubscriptionMapper {

    private final UserRepositary userRepositary;
    private final SubscriptionPlanRepositary subscriptionPlanRepositary;


    public SubscriptionDto toDto(Subscription subscription) throws SubscriptionException {

        if (subscription == null) {
            return null;
        }

        SubscriptionDto subscriptionDto = new SubscriptionDto();

        // Plan details
        if (subscription.getPlan() != null) {
            subscriptionDto.setPlanId(subscription.getPlan().getId());
        }

        subscriptionDto.setPlanName(subscription.getPlanName());
        subscriptionDto.setPlanCode(subscription.getPlanCode());
        subscriptionDto.setPrice(subscription.getPrice());
        subscriptionDto.setCurrency(
                subscription.getPlan() != null
                        ? subscription.getPlan().getCurrency()
                        : null
        );
        subscriptionDto.setMaxBooksAllowed(subscription.getMaxBooksAllowed());
        subscriptionDto.setMaxDaysPerBooks(subscription.getMaxDaysPerBooks());

        // Subscription details
        subscriptionDto.setAutoRenew(subscription.getAutoRenew());
        subscriptionDto.setCancelledAt(subscription.getCancelledAt());
        subscriptionDto.setCancelReason(subscription.getCancelReason());
        subscriptionDto.setNotes(subscription.getNotes());

        // Subscription dates
        subscriptionDto.setStartDate(subscription.getStartDate());
        subscriptionDto.setEndDate(subscription.getEndDate());

        // Subscription status
        subscriptionDto.setIsActive(subscription.getIsActive());
        subscriptionDto.setIsExpired(subscription.isExpired());
        subscriptionDto.setIsValid(subscription.isValid());

        // Audit fields
        subscriptionDto.setCreatedAt(subscription.getCreatedAt());
        subscriptionDto.setUpdatedAt(subscription.getUpdatedAt());

        return subscriptionDto;
    }


    public Subscription toEntity(
            SubscriptionDto subscriptionDto,
            SubscriptionPlan plan,
            User user
    ) {

        if (subscriptionDto == null) {
            return null;
        }

        Subscription subscription = new Subscription();

        // Do not set Subscription ID.
        // Database will generate it.

        subscription.setUser(user);
        subscription.setPlan(plan);
        subscription.setNotes(subscriptionDto.getNotes());

        return subscription;
    }


    @SneakyThrows
    public List<SubscriptionDto> toDtoList(List<Subscription> subscriptions){
        if (subscriptions == null){
            return null;
        }
        return subscriptions.stream()
                .map(this :: toDto)
                .collect(Collectors.toList()
                );
    }

}
