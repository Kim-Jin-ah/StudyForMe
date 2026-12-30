class Solution {
    public int solution(int[] bandage, int health, int[][] attacks) {
        int maxHealth = health;
        int time = 0;
        int success = 0;
        
        for (int i=0; i<attacks.length; i++) {
            int attackTime = attacks[i][0];
            int damage = attacks[i][1];
            
            while (time < attackTime - 1) {
                time++;
                health += bandage[1];
                success++;
                
                if (success == bandage[0]) {
                    health += bandage[2];
                    success = 0;
                }
                
                health = Math.min(health,maxHealth);
            }
            
            health -= damage;
            success = 0;
            
            if (health <= 0) {
                return -1;
            }
            
            time = attackTime;
        }
        
        return health;
    }
}

// 풀이전략 ,핵심 아이디어
// 공격이 없는 시간에는 회복한다, 공격을 받으면 연속 성공 시간을 초기화한다, 회복할 때마다 최대 체력을 초과하지 않도록 한다 를 잘 활용하는 것이 핵심
// time < attackTime -1 의 조건을 잘 활용해야 함 -> 공격이 들어오는 시간에는 회복이 아닌 공격을 처리해야하기 때문
// 어떤 것을 메인으로 잡고 풀어나가는지 먼저 알아내야 함!
