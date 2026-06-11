package com.tradeflow.order;
import org.springframework.data.domain.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
interface TradeOrderRepository extends JpaRepository<TradeOrder,Long>{ Page<TradeOrder> findByDeletedFalse(Pageable p); }
interface OrderTimelineRepository extends JpaRepository<OrderTimeline,Long>{ List<OrderTimeline> findByOrderIdOrderByEventTimeAsc(Long orderId); }
interface PaymentRepository extends JpaRepository<Payment,Long>{ List<Payment> findByOrderIdAndDeletedFalse(Long orderId); }
interface OrderCostRepository extends JpaRepository<OrderCost,Long>{ List<OrderCost> findByOrderIdAndDeletedFalse(Long orderId); }
