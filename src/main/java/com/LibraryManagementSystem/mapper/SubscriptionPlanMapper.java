package com.LibraryManagementSystem.mapper;

import com.LibraryManagementSystem.dto.SubscriptionPlanDto;
import com.LibraryManagementSystem.model.SubscriptionPlan;
import org.springframework.stereotype.Component;


@Component
public class SubscriptionPlanMapper {

    public SubscriptionPlanDto toDto(SubscriptionPlan plan) {

        if (plan == null) {
            return null;
        }

        SubscriptionPlanDto dto = new SubscriptionPlanDto();

        dto.setId(plan.getId());
        dto.setPlanCode(plan.getPlanCode());
        dto.setName(plan.getName());
        dto.setDescription(plan.getDescription());
        dto.setDurationDays(plan.getDurationDays());
        dto.setPrice(plan.getPrice());
        dto.setCurrency(plan.getCurrency());
        dto.setMaxBookAllowed(plan.getMaxBookAllowed());
        dto.setMaxDaysPerBook(plan.getMaxDaysPerBook());
        dto.setBadgeText(plan.getBadgeText());
        dto.setIsActive(plan.getIsActive());
        dto.setIsFeatured(plan.getIsFeatured());
        dto.setDisplayOrder(plan.getDisplayOrder());
        dto.setAdminNotes(plan.getAdminNotes());
        dto.setCreatedAt(plan.getCreatedAt());
        dto.setUpdatedAt(plan.getUpdatedAt());
        dto.setCreatedBy(plan.getCreatedBy());
        dto.setUpdatedBy(plan.getUpdatedBy());

        return dto;
    }

    public SubscriptionPlan toEntity(SubscriptionPlanDto dto) {

        if (dto == null) {
            return null;
        }

        SubscriptionPlan plan = new SubscriptionPlan();

        plan.setId(dto.getId());
        plan.setPlanCode(dto.getPlanCode());
        plan.setName(dto.getName());
        plan.setDescription(dto.getDescription());
        plan.setDurationDays(dto.getDurationDays());
        plan.setPrice(dto.getPrice());
        plan.setCurrency(dto.getCurrency());
        plan.setMaxBookAllowed(dto.getMaxBookAllowed());
        plan.setMaxDaysPerBook(dto.getMaxDaysPerBook());
        plan.setBadgeText(dto.getBadgeText());
        plan.setIsActive(dto.getIsActive() == null || dto.getIsActive());
        plan.setIsFeatured(dto.getIsFeatured() != null && dto.getIsFeatured());
        plan.setDisplayOrder(dto.getDisplayOrder() != null ? dto.getDisplayOrder() : 0);
        plan.setAdminNotes(dto.getAdminNotes());

        return plan;
    }

    public void updateEntity(SubscriptionPlanDto dto, SubscriptionPlan plan) {

        if (dto == null || plan == null) {
            return;
        }

        if (dto.getPlanCode() != null) {
            plan.setPlanCode(dto.getPlanCode());
        }

        if (dto.getName() != null) {
            plan.setName(dto.getName());
        }

        if (dto.getDescription() != null) {
            plan.setDescription(dto.getDescription());
        }

        if (dto.getDurationDays() != null) {
            plan.setDurationDays(dto.getDurationDays());
        }

        if (dto.getPrice() != null) {
            plan.setPrice(dto.getPrice());
        }

        if (dto.getCurrency() != null) {
            plan.setCurrency(dto.getCurrency());
        }

        if (dto.getMaxBookAllowed() != null) {
            plan.setMaxBookAllowed(dto.getMaxBookAllowed());
        }

        if (dto.getMaxDaysPerBook() != null) {
            plan.setMaxDaysPerBook(dto.getMaxDaysPerBook());
        }

        if (dto.getBadgeText() != null) {
            plan.setBadgeText(dto.getBadgeText());
        }

        if (dto.getIsActive() != null) {
            plan.setIsActive(dto.getIsActive());
        }

        if (dto.getIsFeatured() != null) {
            plan.setIsFeatured(dto.getIsFeatured());
        }

        if (dto.getDisplayOrder() != null) {
            plan.setDisplayOrder(dto.getDisplayOrder());
        }

        if (dto.getAdminNotes() != null) {
            plan.setAdminNotes(dto.getAdminNotes());
        }
    }

}