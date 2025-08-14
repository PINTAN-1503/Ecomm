package com.pintan.Ecomm.repo;

import com.pintan.Ecomm.dto.OrderDTO;
import com.pintan.Ecomm.model.Orders;
import com.pintan.Ecomm.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Queue;

public interface OrderRepository extends JpaRepository<Orders,Long> {

    @Query("Select o from Orders o Join FETCH o.user")
    List<Orders> findAllOrdersWithUsers();

    List<Orders> findByUser(User user);
}
