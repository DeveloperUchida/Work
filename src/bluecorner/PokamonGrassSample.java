package bluecorner;

import java.util.Random;

import fighter.PolamonGrass;

public class PokamonGrassSample extends PolamonGrass {

    public PokamonGrassSample() {
        super(20, 0, 54, 16, 10);
    }

    @Override
    public String getName() {
        return "草サンプル青";
    }

    @Override
    public boolean isSpecialAttack(int turn, int opHp, int opPow, int opDef) {
        if (turn <= 2) {
            if (opPow <= 15){
                return true;
            }
        }
        return false;
    }

    @Override
    public int getAttackType(int turn, int opHp, int opPow, int opDef) {
        if (opDef > 20) {
            return FULLPOW_ATTACK;
        }
        return NORMAL_ATTACK;
    }
}
