SELECT CART_ID
FROM CART_PRODUCTS
WHERE NAME IN ('Yogurt','Milk')
GROUP BY CART_ID
HAVING COUNT(DISTINCT NAME) = 2
ORDER BY CART_ID;

-- 풀이전략, 핵심 아이디어
-- 우유와 요거트가 모두 있는 장바구니를 선택할 때 상품 종류를 중복없이 세야 하므로
-- HAVING COUNT(DISTINCT NAME) = 2 를 써야하는 것이 핵심 -> 기억하기!
