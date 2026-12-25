SELECT payment_installments, COUNT(DISTINCT order_id) as order_count, MIN(payment_value) as min_value, MAX(payment_value) as max_value, AVG(payment_value) as avg_value
FROM olist_order_payments_dataset
WHERE PAYMENT_TYPE = 'credit_card'
GROUP BY payment_installments;

-- 풀이전략, 핵심 아이디어
-- 문제 잘 읽기!!
-- DISTINCT 까먹지 말기
