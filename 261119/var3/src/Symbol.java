public enum Symbol {
    X, O, EMPTY;

    public char toChar() {
        switch (this) {
            case X: return 'X';
            case O: return 'O';
            default: return ' ';
        }
    }
}