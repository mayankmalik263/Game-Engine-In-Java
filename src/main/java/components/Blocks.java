package components;

import jade.Component;

public class Blocks {

    public static class BreakableBlock extends Component {
        private boolean isBroken = false;

        public void breakBlock() {
            if (!isBroken) {
                isBroken = true;
                // Add particle effects
                // Mark GameObject for destruction
            }
        }
    }

    public static class QuestionBlock extends Component {
        public enum ItemType {
            Coin,
            Mushroom,
            FireFlower
        }

        private boolean isEmpty = false;
        private ItemType contents = ItemType.Coin;

        public void hit() {
            if (!isEmpty) {
                isEmpty = true;
                // Spawn item based on contents
                // Change sprite to empty block
            }
        }
    }
}
