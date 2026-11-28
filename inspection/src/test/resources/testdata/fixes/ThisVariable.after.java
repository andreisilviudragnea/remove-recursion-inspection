import java.util.ArrayDeque;
import java.util.Deque;

class ThisVariable {

  private ThisVariable getRoot() {
      final Deque<GetRootFrame> stack = new ArrayDeque<>();
      stack.push(new GetRootFrame());
      ThisVariable ret = null;
      while (!stack.isEmpty()) {
          final GetRootFrame frame = stack.peek();
          switch (frame.block) {
              case 0: {
                  if (getParent() instanceof ThisVariable) {
                      stack.push(new GetRootFrame());
                      frame.block = 3;
                      break;
                  } else {
                      ret = this;
                      stack.pop();
                      break;
                  }
              }
              case 3: {
                  ThisVariable temp = ret;
                  ret = temp;
                  stack.pop();
                  break;
              }
          }
      }
      return ret;
  }

    private static class GetRootFrame {
        private int block;

        private GetRootFrame() {
        }
    }

    public Object getParent() {
    return null;
  }
}