class Logger{
    private static Logger log;
    private Logger(){

    }
    public static Logger getinstance(){
        if(log == null){
            log = new Logger();
        }
        return log;
    }
}
class SingletonPatternExample{
    public static void main(String[] args) {
        Logger l1 = Logger.getinstance();
        Logger l2 = Logger.getinstance();
        System.out.println(l1.hashCode());
        System.out.println(l2.hashCode());
    }
}