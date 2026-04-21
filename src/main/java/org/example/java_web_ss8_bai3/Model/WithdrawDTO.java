package org.example.java_web_ss8_bai3.Model;

import org.example.java_web_ss8_bai3.Config.WithdrawAmountConstraint;
import jakarta.validation.constraints.NotNull;

public class WithdrawDTO {
    @NotNull(message = "Không để trống")
    @WithdrawAmountConstraint
    private Long withdrawAmount;

    public Long getWithdrawAmount() { return withdrawAmount; }
    public void setWithdrawAmount(Long withdrawAmount) { this.withdrawAmount = withdrawAmount; }
}