public enum UIMessages {
    CONTINUE("Press any key to continue");

    private String message;
    
    UIMessages(String message) {
        this.message = message;
    }
    
    @Override
    public String toString() {
        return message;
    }
}
