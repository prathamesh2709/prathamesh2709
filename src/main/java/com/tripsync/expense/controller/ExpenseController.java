package com.tripsync.expense.controller;

import com.tripsync.expense.dto.CreateExpenseRequest;
import com.tripsync.settlement.dto.CreateSettlementRequest;
import com.tripsync.expense.dto.MemberBalanceResponse;
import com.tripsync.expense.service.BalanceService;
import com.tripsync.expense.service.ExpenseService;
import com.tripsync.settlement.service.SettlementService;
import com.tripsync.trip.repository.TripMemberRepository;
import com.tripsync.user.entity.User;
import com.tripsync.user.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trips/{tripId}")
@RequiredArgsConstructor
public class ExpenseController {

    private final ExpenseService expenseService;
    private final SettlementService settlementService;
    private final BalanceService balanceService;
    private final UserRepository userRepository;
    private final TripMemberRepository tripMemberRepository;

    @PostMapping("/expenses")
    public ResponseEntity<Void> createExpense(
            @PathVariable Long tripId,
            @Valid @RequestBody CreateExpenseRequest request,
            Authentication authentication
            )
    {
        User currentUser = getCurrentUser(authentication);
        expenseService.createExpense(tripId,currentUser.getId(),request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @GetMapping("/balances")
    public ResponseEntity<List<MemberBalanceResponse>> getBalance(
            @PathVariable Long tripId,
            Authentication authentication
    )
    {
        User currentUser = getCurrentUser(authentication);
        if(!tripMemberRepository.existsByTrip_IdAndUser_Id(tripId,currentUser.getId()))
        {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        return ResponseEntity.ok(balanceService.getBalance(tripId));
    }

    @GetMapping("/settlements")
    public ResponseEntity<Void> createSettlement(
            @PathVariable Long tripId,
            @Valid @RequestBody CreateSettlementRequest request,
            Authentication authentication
            )
    {
        User currentUser = getCurrentUser(authentication);
        settlementService.createSettlement(tripId,currentUser.getId(),request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    private User getCurrentUser(Authentication authentication)
    {
        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(()-> new IllegalArgumentException("Authenticated User not found"));
    }


}
