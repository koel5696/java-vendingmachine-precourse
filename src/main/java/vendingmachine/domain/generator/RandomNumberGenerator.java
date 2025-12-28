package vendingmachine.domain.generator;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;

public class RandomNumberGenerator implements NumberGenerator {

    @Override
    public int generate(List<Integer> change) {
        return Randoms.pickNumberInList(change);
    }
}
