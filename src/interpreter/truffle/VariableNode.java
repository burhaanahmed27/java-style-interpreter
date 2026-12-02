package interpreter.truffle;

import com.oracle.truffle.api.frame.FrameSlotTypeException;
import com.oracle.truffle.api.frame.VirtualFrame;

public class VariableNode extends ExpressionNode{

    private final int slot;

    public VariableNode(int slot){
        this.slot = slot;
    }

    @Override
    public int execute(VirtualFrame frame) {
        try {
            return frame.getInt(slot);
        } catch (FrameSlotTypeException e) {
            throw new RuntimeException("Invalid variable access", e);
        }
    }
}
