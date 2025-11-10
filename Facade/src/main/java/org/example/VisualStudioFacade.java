package org.example;

class VisualStudioFacade {
    private final TextEditor textEditor;
    private final Compiler compiler;
    private final CLR clr;

    public VisualStudioFacade(TextEditor te, Compiler compile, CLR clr) {
        this.textEditor = te;
        this.compiler = compile;
        this.clr = clr;
    }

    public void start() {
        textEditor.createCode();
        textEditor.save();
        compiler.compile();
        clr.execute();
    }

    public void stop() {
        clr.finish();
    }
}
