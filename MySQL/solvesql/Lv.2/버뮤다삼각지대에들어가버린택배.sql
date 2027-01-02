SELECT DATE(order_delivered_carrier_date) as delivered_carrier_date, COUNT(order_id) as orders
FROM olist_orders_dataset
WHERE order_delivered_carrier_date is not NULL
  and order_delivered_customer_date is NULL
  and order_delivered_carrier_date LIKE "2017-01%"
GROUP BY DATE(order_delivered_carrier_date)
ORDER BY delivered_carrier_date;

-- 풀이전략, 핵심 아이디어
-- DATE()로 날짜와 시간이 함께 있는 값을 날짜만 남기고 변환할 때 사용함 기억해두기
-- 같은 날짜의 택배가 있을 수 있고, 날짜 기준으로 수를 세야하므로 GROUP BY가 필요하다는 과정도 기억하기
