package com.designpatterns.behavioral.state;

/**
 * State interface altering how canvas clicks are handled based on the active editor tool.
 */
public interface ToolState {
    String name();

    String onClick(EditorContext context, String target);

    final class EditorContext {
        private ToolState state;

        public EditorContext(ToolState initialState) {
            this.state = initialState;
        }

        public void setState(ToolState state) {
            this.state = state;
        }

        public ToolState getState() {
            return state;
        }

        public String click(String target) {
            return state.onClick(this, target);
        }
    }

    final class SelectState implements ToolState {
        @Override
        public String name() {
            return "Select";
        }

        @Override
        public String onClick(EditorContext context, String target) {
            return "Selected " + target;
        }
    }

    final class DrawClassState implements ToolState {
        @Override
        public String name() {
            return "DrawClass";
        }

        @Override
        public String onClick(EditorContext context, String target) {
            context.setState(new SelectState());
            return "Created class " + target + " -> switched to Select";
        }
    }

    final class ConnectState implements ToolState {
        private String first;

        @Override
        public String name() {
            return "Connect";
        }

        @Override
        public String onClick(EditorContext context, String target) {
            if (first == null) {
                first = target;
                return "Picked source " + first + "; awaiting target";
            }
            String result = "Connected " + first + " -> " + target;
            first = null;
            context.setState(new SelectState());
            return result + " -> switched to Select";
        }
    }
}
