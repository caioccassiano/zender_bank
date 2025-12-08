package com.br.zender.zender_bank.validators;

import com.br.zender.zender_bank.entities.User;
import com.br.zender.zender_bank.exceptions.InsufficientBalanceException;
import com.br.zender.zender_bank.exceptions.UserInactiveException;

import java.math.BigDecimal;

public class UserValidator {

    public void validateUserIsActive(User user) throws UserInactiveException {
        if (!user.isActive()){
            throw new UserInactiveException("User " + user.getId() + " is not active}");
        }
    }

    public void validateUserHasEnoughBalance(User user, BigDecimal amount) throws InsufficientBalanceException {
        if (user.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("User " + user.getId() + " has insufficient balance");
        }
    }
}
