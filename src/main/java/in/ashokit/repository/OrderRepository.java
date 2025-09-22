package in.ashokit.repository;

import in.ashokit.entity.Order;
import in.ashokit.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository  //optional
public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByCustomerId(Long customerId);

    @Query(value = "SELECT o.orderId, o.orderStatus FROM Order o")
    List<Object[]> fetchAllOrders();

    @Query(value = "SELECT * FROM ORDERS WHERE ORDER_STATUS = ?", nativeQuery = true)
    List<Order> fetchOrdersByStatus(String status);

}
