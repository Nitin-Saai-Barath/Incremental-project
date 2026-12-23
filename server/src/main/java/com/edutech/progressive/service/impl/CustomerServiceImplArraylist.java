package com.edutech.progressive.service.impl;

import com.edutech.progressive.entity.Customers;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
@Service 
public class CustomerServiceImplArraylist {
    private List<Customers> customersList=new ArrayList<>();

    public List<Customers> getAllCustomers() throws SQLException {
        return customersList;
    }

    public int addCustomer(Customers customers)  {
        customersList.add(customers);
        return customersList.size();
    }

    public List<Customers> getAllCustomersSortedByName()  {
        // List<Customers> sortedCustomers=new ArrayList<>(customersList);
        Collections.sort(customersList);
        return customersList;
    }
    public void updateCustomer(Customers customers){
        for(int i=0;i<customersList.size();i++){
            if(customersList.get(i).getCustomerId()==customers.getCustomerId()){
                customersList.set(i, customers);
                break;
            }
        }
    }
    public void emptyArrayList() {
        customersList=new ArrayList<>();
    }
}