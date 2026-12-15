
class Solution {
    public int solution(int[] bandage, int health, int[][] attacks) {

        int maxHealth = health;
        int time = 0;
        int success = 0;

        for (int i = 0; i < attacks.length; i++) {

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

                health = Math.min(health, maxHealth);
            }

            health -= damage;
            success = 0;
            time = attackTime;

            if (health <= 0) {
                return -1;
            }
        }

        return health;
    }
}
