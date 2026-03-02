package com.app.org;

/*
 * Intentionally awful Java code to trigger >100 code quality violations.
 * Categories include: style, naming, complexity, security (hardcoded secrets, SQL/command injection),
 * resource leaks, concurrency, deprecated APIs, misuse of equals/hashCode, exception handling, etc.
 * DO NOT USE IN PRODUCTION.
 */

import java.util.*;                        // V1: Star import
import java.util.logging.Logger;
import java.io.*;                          // V2: Star import
import java.sql;                      // V6: Unused import
import static java.lang.Math.*;            // V7: Unused static import
import javax.net.ssl.*;                    // V8: Unused import

// V9: Using default package (no package declaration)

// V10: God class, too many responsibilities, long file
public class BadApp {                      // Main public class

    // V11: Public mutable static field (global state)
    public static final List<String> sharedList = new ArrayList<String>(); // V12: Raw type (no generics)
    // V13: Public mutable array (exposed directly)
    public static final String[] globalData = new String[] { "a", "b", "c" };

    // V14: Hardcoded credentials / secrets
    public static final String PASSWORD = "P@ssw0rd!";     // Sensitive literal
    public static final String API_KEY = "sk_live_123456"; // Sensitive literal

    // V15: Non-final static "constant"
    public static final String ENV = "prod";

    // V16: Mutable static non-thread-safe counter
    public static final int counter = 0;

    // V18: Overly broad access modifier for internal detail
    public static final HashMap<Integer,String> config = new HashMap<	>(); // V19: Raw type


    // V21: Declaring a field shadowed later
    private static String path = "file.txt";

    // V22: Unnecessarily synchronized method doing blocking I/O
    public static synchronized void printSlow(String s){   // sync for no reason
        try{
            Thread.sleep(50);	                         // V24: System.out instead of logger
            Logger.getLogger(s);                          // V24: System.out instead of logger
        }catch(Exception e){                                // V25: Swallowing generic Exception
            // V26: Empty catch block
        }
    }

    public static void main(String[] args){
        // V27: Ignoring command-line args sanity
        System.out.println("Starting BadApp");              // V28: System.out instead of logger

        // V29: Overly long method body (main doing too much)
        // V30: Duplicate code blocks (copy-pasted below multiple times)
        for(int i=0;i<3;i++){
            counter++;                                      // V31: Mutable static without synchronization
        }
        
        String s1 = "hello"; // V38
        String s2 = "world"; // V39
        double piApprox = 3.14; // V40: Magic number

        // V41: Comparing strings with '=='
        if(s1 == "hello"){ Logger.getLogger("Bad Compare"); } // V42: System.out

       int unboxed = 10;
       

        // V47: Overly broad catch with ignored exception
        try {
            riskyMethod("name", "DROP TABLE users;");       // V48: SQL injection in callee
        } catch(Exception t){                               // V49: Catch Throwable
            // V50: Empty catch
        }

        // V51: Deprecated API usage
        Thread t = new Thread(new BadRunnable());
        
        // V52: Calling run() directly instead of start()
        t.run();

        // V53: Unchecked cast
        Object x = "x";
        List <String>y = (List<String>)x; // ClassCastException at runtime likely

        // V54: Hardcoded path separator and path
        String p = "C:\\temp\\file.txt";

        // V55: Inefficient string concatenation in loop
        String big = "";
        for(int i=0;i<100;i++){
            big = big + i; // V56: String concatenation in loop; use StringBuilder
        }

        // V57: Raw type collection misuse
        List items = new ArrayList();
        items.add("one");
        items.add(2); // mixing types

        // V58: Leaking resources (FileInputStream not closed)
        try{
            FileInputStream fis = new FileInputStream(path); // V59: Uses class field 'path'
            byte[] buf = new byte[1024];
            fis.read(buf); // V60: Ignoring result of read()
            // V61: fis not closed
        } catch(Exception ex){
            // V62: Empty catch
        }

        // V63: Reflection of internally mutable data
        System.out.println(Arrays.toString(GLOBAL_DATA));
        // V64: Returning internal mutable arrays (see method below)

        // V65: Suspicious equals()/hashCode() contract violation demonstration
        WeirdEquals we1 = new WeirdEquals(1);
        WeirdEquals we2 = new WeirdEquals(1);
        System.out.println("Equals? " + we1.equals(we2)); // may be inconsistent

        // V66: Busy-wait loop
        long start = System.currentTimeMillis();
        while(System.currentTimeMillis() - start < 5){
            // spin
        }

        // V67: Insecure Random for security
        Random r = new Random(); 
        String token = "" + r.nextInt(); // V68: Predictable token

        // V69: Duplicated literal magic numbers used repeatedly
        int size = 42; 
        int limit = 42; 

        // V70: Double-checked locking without volatile in BadSingleton (see class)
        BadSingleton s = BadSingleton.getInstance();

        // V71: SQL Injection
        String userInput = args.length > 0 ? args[0] : "admin' OR '1'='1";
        DB.runQuery("SELECT * FROM users WHERE name = '" + userInput + "'"); // concatenation

        // V72: Command injection
        try {
            Runtime.getRuntime().exec("sh -c echo " + userInput); // user-controlled
        } catch (IOException io) {
            // V73: Swallowed exception
        }

        // V74: Swallowing InterruptedException and not resetting thread interrupt
        try {
            Thread.sleep(10);
        } catch (InterruptedException ie){
            // ignore
        }

        // V75: Using Date/Calendar incorrectly / old API misuse
        Date date = new Date();
        date.setYear(120); // deprecated methods

        // V76: Cloneable misused in DTO below
        DTO dto = new DTO();
        try {
            dto.clone(); // shallow, unsafe
        } catch (CloneNotSupportedException ex){
            // ignore
        }

        // V77: Serial without serialVersionUID warning in Serializable class below

        // V78: Unused results
        "HELLO".toLowerCase();

        // V79: Magic sleep with no backoff/retry policy
        try { Thread.sleep(5); } catch(Exception ignored){}

        // V80: Overly complex if chain with duplicated logic
        int n = 3;
        if(n==1){ printSlow("1"); } 
        else if(n==2){ printSlow("2"); } 
        else if(n==3){ printSlow("3"); } 
        else if(n==4){ printSlow("4"); } 
        else if(n==5){ printSlow("5"); } 
        else { printSlow("other"); } // repetitive

        // V81: Shadowing of field with local variable
        String path = "/tmp/data.txt"; // shadows class field
        System.out.println(path);

        // V82: Ignored AutoCloseable opportunity (no try-with-resources)
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(path));
            String line;
            while((line = br.readLine()) != null){
                // V83: Logging sensitive data to stdout
                System.out.println("LINE: " + line);
            }
        } catch(IOException ioe){
            // V84: Swallowed
        } finally {
            try { if(br!=null) br.close(); } catch(IOException ignored){}
        }

        // V85: Insecure SSL context creation (example of misuse—does nothing here)
        try {
            SSLContext ctx = SSLContext.getInstance("TLS");
            ctx.init(null, new TrustManager[]{new InsecureTrustAllManager()}, new java.security.SecureRandom()); // trust all
        } catch (Exception ex){
            // V86: Swallowed
        }

        // V87: Thread-safety issue (mutating sharedList without sync)
        sharedList.add("x");

        // V88: Unclear, misleading names
        int l = 1; int O = 2; // l vs O confusion

        // V89: Long parameter list in method
        Util.doEverything(1,2,3,4,5,6,7,8,9,10,"x","y",true,false);

        // V90: Duplicated code region repeated again
        for(int i=0;i<3;i++){
            counter++;
        }

        // V91: Comparing floating points directly
        if(piApprox == 3.14){ System.out.println("equal"); }

        // V92: Unused synchronized block
        synchronized (BadApp.class){
            // nothing meaningful
        }

        // V93: Unnecessary use of Hashtable/Vector legacy collections
        Hashtable ht = new Hashtable();
        Vector v = new Vector();
        v.add("a"); v.add("b");

        // V94: Calling System.gc() suggestion
        System.gc();

        // V95: Unnecessary finalizer usage in a class below (LeakyResource)

        // V96: Multiple returns and deep nesting antipattern
        if(userInput != null){
            if(userInput.length()>0){
                if(!userInput.isEmpty()){
                    if(userInput.trim().length()>0){
                        System.out.println("userInput seems non-empty");
                    } else { return; }
                } else { return; }
            } else { return; }
        } else { return; }

        // V97: Dead code/unreachable from returns above (but still present)
        System.out.println("This might not execute.");

        // V98: Exception as control flow
        try {
            throw new RuntimeException("flow");
        } catch (RuntimeException ex){
            // ignore
        }

        // V99: Unused method call results
        Util.returnMutableArray();

        // V100: Using System.err directly
        System.err.println("done with bad things");

        // V101: Excessive comments and annotation clutter (see throughout)
        // V102: Too many responsibilities in main
        // V103: No unit tests
        // V104: No input validation sanitation upstream

        // V105: Hidden bug—Integer overflow possibility (counter)
        for(int i=0;i<Integer.MAX_VALUE; i++){ // impractical loop
            if(i==5) break; // break early, pointless loop
        }

        // V106: Useless boolean expression
        if(true || false){}

        // V107: Duplicate literal strings
        System.out.println("duplicate"); System.out.println("duplicate");

        // V108: Method call ignoring security best practices (see DB.runQuery)
        // V109: Race condition potential on sharedList iteration
        try {
            for(Object obj: sharedList){
                System.out.println(obj);
            }
        } catch (ConcurrentModificationException cme){
            // swallow
        }

        // V110: Ignoring character encodings
        try {
            byte[] bytes = "text".getBytes(); // platform default
        } catch (Exception ignore){}

        // V111: Misuse of Optional (not used here but placeholder comment)
        // V112: Logging before checking log level (not applicable)

        // V113: Non-deterministic order reliance via HashMap iteration
        config.put("a",1); config.put("b",2);
        for(Object k: config.keySet()){
            System.out.println(k);
        }

        // V114: Violates Law of Demeter in Util.doDeep()
        Util.doDeep();

        // V115: Potential memory leak via static caches not cleared
        Util.cache.put("k","v");

        // V116: Use of Thread.sleep as timing
        try { Thread.sleep(1); } catch(Exception ex){}

        // V117: Calling finalize() explicitly (bad)
        LeakyResource lr = new LeakyResource();
        try {
			lr.finalize();
		} catch (Throwable e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

        // V118: Direct use of System.exit in library-like code
        if("prod".equals(ENV)){
            // do nothing
        } else {
            System.exit(0);
        }

        // V119: Using default locale in formatting
        System.out.println(String.format("Pi=%.2f", piApprox));

        // V120: Inefficient contains in list in a loop
        for(int i=0;i<10;i++){
            if(items.contains(i)){
                System.out.println("found");
            }
        }
    }

    // V121: Method returning internal mutable array reference
    public static String[] getGlobalData(){
        return GLOBAL_DATA;
    }

    // V122: Risky method with SQL injection and exception swallowing
    public static void riskyMethod(String name, String dangerousSql){
        Connection conn = null; Statement st = null; // V123: Not closed in all paths
        try{
            // V124: Hardcoded JDBC URL, user, password
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/test","root","root");
            st = conn.createStatement(); // V125: No PreparedStatement
            st.executeUpdate(dangerousSql); // V126: executing user-controlled SQL
        }catch(Exception ex){
            // V127: Swallow
        } finally {
            try{ if(st!=null) st.close(); } catch(Exception ignore){}
            // V128: conn not closed in finally (leak)
        }
    }
}

// Additional top-level classes in the same file (some tools flag this)

// V129: Class with equals but no hashCode, and weird equals logic
class WeirdEquals {
    int id; // V130: Package-private field
    public WeirdEquals(int id){
        this.id = id;
    }
    @Override
    public boolean equals(Object o){
        // V131: equals based on randomness (nonsensical)
        return o instanceof WeirdEquals && ((WeirdEquals)o).id == this.id && new Random().nextBoolean();
    }
    // V132: Missing hashCode with equals override
}

// V133: Non-thread-safe singleton with double-checked locking without volatile
class BadSingleton {
    private static BadSingleton instance; // should be volatile
    private BadSingleton(){
        // V134: Exposing 'this' in constructor
        BadApp.sharedList.add(this);
    }
    public static BadSingleton getInstance(){
        if(instance == null){
            synchronized (BadSingleton.class){
                if(instance == null){
                    instance = new BadSingleton();
                }
            }
        }
        return instance;
    }
}

// V135: Runnable with side effects and no proper error handling
class BadRunnable implements Runnable {
    public void run(){
        // V136: Unbounded thread creation demonstration (commented)
        try {
            // new Thread(this).start(); // recursion
        } catch (Exception e){
            // V137: Swallow
        }
    }
}

// V138: DTO implements Cloneable, Serializable without serialVersionUID and bad clone
class DTO implements Cloneable, Serializable {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public List data = new ArrayList(); // V139: Raw type field
    public Object clone() throws CloneNotSupportedException {
        return super.clone(); // V140: shallow clone risk
    }
    // V141: Missing serialVersionUID
}

// V142: Class with finalize() method used (bad practice) and resource leak patterns
class LeakyResource {
    private InputStream in;
    public LeakyResource(){
        try {
            in = new FileInputStream("leaky.txt"); // V143: Not closed
        } catch (Exception e){
            // V144: Swallow
        }
    }
    @Override
    protected void finalize() throws Throwable {
        // V145: Using finalize instead of try-with-resources
        if(in != null){
            try { in.close(); } catch (IOException ignore){}
        }
        super.finalize();
    }
}

// V146: Utility class with non-private constructor and only static members
class Util {
    public static Map cache = new HashMap(); // V147: Raw type + public static mutable
    Util(){} // V148: Should be private

    // V149: Long parameter list, magic numbers, no validation
    public static int doEverything(int a,int b,int c,int d,int e,int f,int g,int h,int i,int j,String x,String y,boolean z1,boolean z2){
        int result = 0;
        if(z1){
            result += a+b+c+d+e; // V150: Long expression, magic
        } else {
            result += f+g+h+i+j; // V151: Duplicate logic
        }
        if("x"==x){ // V152: String compare with ==
            result++;
        }
        return result;
    }

    // V153: Law of Demeter violation via deep chain mock
    public static void doDeep(){
        new DeepA().getB().getC().getD().action();
    }

    // V154: Returns internal mutable array reference
    public static String[] returnMutableArray(){
        return BadApp.GLOBAL_DATA;
    }
}

class DeepA { 
    DeepB getB(){ return new DeepB(); } 
}
class DeepB { 
    DeepC getC(){ return new DeepC(); } 
}
class DeepC { 
    DeepD getD(){ return new DeepD(); } 
}
class DeepD { 
    void action(){ System.out.println("deep"); } // V155: System.out in deep call
}

// V156: Database helper with unsafe practices
class DB {
    public static void runQuery(String sql){
        Connection c = null; Statement s = null; ResultSet rs = null;
        try{
            c = DriverManager.getConnection("jdbc:mysql://localhost/test","root","root"); // V157: Hardcoded creds
            s = c.createStatement(); // V158: No PreparedStatement
            rs = s.executeQuery(sql); // V159: Potential injection
            while(rs.next()){
                System.out.println(rs.getString(1)); // V160: System.out for DB results
            }
        } catch(Exception ex){
            // V161: Swallow
        } finally {
            // V162: Incorrect resource close order and partial leaks
            try{ if(rs!=null) rs.close(); } catch(Exception ignore){}
            try{ if(s!=null) s.close(); } catch(Exception ignore){}
            // V163: Connection not closed
        }
    }
}

// V164: Insecure trust manager
class InsecureTrustAllManager implements X509TrustManager {
    public java.security.cert.X509Certificate[] getAcceptedIssuers(){ return null; } // V165: Returning null
    public void checkClientTrusted(java.security.cert.X509Certificate[] chain, String authType){} // V166: Trust all
    public void checkServerTrusted(java.security.cert.X509Certificate[] chain, String authType){} // V167: Trust all
}