package com.example.accounts.service;

import com.example.accounts.dto.CustomerDto;
import java.util.List;

public interface AccountsService {

    void createAccont(CustomerDto customerDto);

    CustomerDto fetchAccount(String mobileNumber);

    boolean updateAccount(CustomerDto customerDto);

    boolean deleteAccount(String mobileNumber);


}
