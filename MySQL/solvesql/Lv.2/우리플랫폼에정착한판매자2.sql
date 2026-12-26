SELECT seller_id, COUNT(DISTINCT order_id) as orders
FROM olist_order_items_dataset
WHERE price >= 50
GROUP BY seller_id
HAVING COUNT(DISTINCT order_id) >= 100
ORDER BY orders DESC;

-- 풀이전략, 핵심 아이디어
-- 상품 개수가 아닌 주문 건수를 세야한다는 점 주의
-- 상품 가격이 50달러 이상인 상품이 포함된 주문을 판매자별로 몇 건 판매했는지 집계하는 것
-- 문제 이해가 우선!!!
