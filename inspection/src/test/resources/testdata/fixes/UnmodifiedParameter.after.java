import java.awt.*;
import java.util.ArrayDeque;
import java.util.Deque;

class UnmodifiedParameter {

  private static boolean hasAncestor(Container child, Container ancestor) {
      final Deque<HasAncestorFrame> stack = new ArrayDeque<>();
      stack.push(new HasAncestorFrame(child, ancestor));
      boolean ret = false;
      while (!stack.isEmpty()) {
          final HasAncestorFrame frame = stack.peek();
          switch (frame.block) {
              case 0: {
                  if (frame.child == null) {
                      ret = false;
                      stack.pop();
                      break;
                  }
                  if (frame.ancestor == null) {
                      ret = true;
                      stack.pop();
                      break;
                  }
                  if (frame.child.getParent() == frame.ancestor) {
                      ret = true;
                      stack.pop();
                      break;
                  }
                  stack.push(new HasAncestorFrame(frame.child.getParent(), frame.ancestor));
                  frame.block = 1;
                  break;
              }
              case 1: {
                  boolean temp = ret;
                  ret = temp;
                  stack.pop();
                  break;
              }
          }
      }
      return ret;
  }

    private static class HasAncestorFrame {
        private Container child;
        private Container ancestor;
        private int block;

        private HasAncestorFrame(Container child, Container ancestor) {
            this.child = child;
            this.ancestor = ancestor;
        }
    }
}