package bluecorner;

import java.util.Random;

import fighter.PokamonFire;

public class PokamonFireSample extends PokamonFire{

    public PokamonFireSample(){
        super(64,0,1,35,0);
    }

    @Override
    public String getName() {
        return "炎サンプル青";
    }
    
    @Override
    public boolean isSpecialAttack(int turn, int opHp, int opPow, int opDef) {

        if(opHp == 0){
            return true;
        }
        return false;
    }

    @Override
    public int getAttackType(int turn, int opHp, int opPow, int opDef) {
        if(opPow > 120){
            return FULLPOW_ATTACK;
        }
        return NORMAL_ATTACK;
    }
    
}
