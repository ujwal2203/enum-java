package EnumarationsJava;
import java.util.Random;
class Start_of_enumarations {
	void information() {
		System.out.println(""
				+ "Before JDK 5 java lack this enumerations feature after the demand of many programmmers the enumerations are finally introduced in java lanaguage in JDK 5."
				+ "Enumerations in java are powerful compared to the enumerations in other langauges."
				
				+ "Enumerations: these are list of named constants. These constants are called enumerations constants. And these enumerations are created using the enum keyword."
				+ "Enumerations defines a class type."
				+ "Identifiers inside the enum are called enumeration constants. Their type is the type of the enumeration in which they are declared."
				+ "These identifers/enum constants constants are called self-typed, in which “self” refers to the enclosing enumeration"
				
				
				+ "By making enumerations into classes, the concept of the enumeration is greatly expanded."
				+ 		" for example: 1. enum can have constructor		2.  enum can have methods 	3. enum can have instance variables 	4. implement interfaces."
				
				+ "How to use a enum: "
				+ "As the enum is a class we can use its instances called enumeration variables same as the primitive data types."
				+ "we can create as many enumaration variables as we can."
				
				+ "we can compare tow enum variables. using relational operator (==) and these euum variable can be used inside a switch statement. see example of swicth"
				+ "Note: In swicth case there we just write the enum constant name without the enum variable. This is because the enum type is implicitly declared inside a switch"
				+ "		 we should write constant name with the enum variable when we print the constant using a println()."
				
				+ "Using the enum variable name then follwed by dot operator then constant name in swicth case cause compilation error."
			);
	}
}

enum example_1 {
	name_constant_1, name_constant_2, name_constant_3
}

class The_enu {
	example_1 e_variable_1; // here the e_variable is called enumeration variable 
	example_1 e_variable_2;
	
	// Using the enumeration variables. Note: methid needed.
	public void the_method() {
		e_variable_1 = example_1.name_constant_1;
		
		// using relational operator
		if(e_variable_1 == example_1.name_constant_1) {
			System.out.println("Equal.");
		}
	}
}

/* example of switch, relational and printing value */
enum enum_switch_and_rational_print {
	The_enum_c_1, The_enum_c_2, The_enum_c_3, The_enum_c_4, The_enum_c_5
}
class enum_switch_relational_print_example {
	public static void the_method() {
		enum_switch_and_rational_print the_enum_v_1;
		the_enum_v_1 = enum_switch_and_rational_print.The_enum_c_1;
		
		// printing value:
		System.out.println("The value pf enum variable 1: " + the_enum_v_1);
		System.out.println();
		
		// using realtional operator 
		the_enum_v_1 = enum_switch_and_rational_print.The_enum_c_2;
		if(the_enum_v_1 == enum_switch_and_rational_print.The_enum_c_2) {
			System.out.println("ap contains the value of enum constant 2");
		}
		
		// switch statement
		switch (the_enum_v_1) { // here we are passing enum variable so no need to use enum var and dot operator.
		case The_enum_c_1:
			System.out.println("This is enum constant 1");
			break;
		case The_enum_c_2:
			System.out.println("This is enum constant 2");
			break;
		case The_enum_c_3:
			System.out.println("This is enum constant 3");
			break;
		case The_enum_c_4:
			System.out.println("This is enum constant 4");
			break;
		case The_enum_c_5:
			System.out.println("This is enum constant 5");
			break;
		default:
			System.out.println("default value.");
			break;
		}
	}
	/* enum_switch_relational_print_example.the_method(); */
}

/* Using values() and valueOf() */
enum the_enum_methods {
	the_enum_constant_1, the_enum_constant_2
}
class Using_values_and_valueOf {
	public void the_info() {
		System.out.println(""
				+ "This methods are public and static and they belong to enum means enum class is used to call these methods."
				+ "enum values() methods returns a array means array var is also require to store the method call."
				+ " values( ) method returns an array that contains a list of the enumeration constants. "
				
				+ "valueOf methods takes a string arrgument. "
				+ "valueOf( ) method returns the enumeration constant whose value corresponds to the string passed in str."
			);
	}
	
	public static void using_values_method() {
		the_enum_methods the_enum_array_1[] = the_enum_methods.values();
		for(the_enum_methods the_e : the_enum_array_1) {
			System.out.println("The values enum constants: " + the_e);
		}
		System.out.println();
		// another method of using values(): using for each loop
		for (the_enum_methods the_e : the_enum_methods.values()) {
			System.out.println("The values of the constants: " + the_e);
		}
		// printing is done using for each loop.
	}
	
	public static void using_the_valueOf_method() {
		the_enum_methods the_enum_var_1 = the_enum_methods.valueOf("the_enum_constant_2");
		System.out.println("The enumeration variable 1 contains: " + the_enum_var_1);
		
	}
	
	public static void the_method_calls() {
		Using_values_and_valueOf.using_values_method();
		System.out.println();
		Using_values_and_valueOf.using_the_valueOf_method();
	}
}

/* 
	C/C++ programmers will notice that Java makes it much easier to translate between the
	human-readable form of an enumeration constant and its binary value than do these other
	languages. 
*/

/* Enumertion is a class but this enum class cannot be instantiated using new */
enum the_enum_constructor_example {
	object_1(10), object_2(11), object_3(12); // enum constants are objects
	
	// objects have constrcutors default is called when enum constants are created
	private int the_values; // enum can have instant variables
	the_enum_constructor_example(int the_values) { // enum can have constructor 
		this.the_values = the_values;
	}
	public int get_values() { // enum can have methods
		return this.the_values; // the_values
	}
}
class Enum_is_a_class_but_no_instatiation {
	public void the_info() {
		System.out.println(""
				+ "It is imporatant to note that the enum constants are object. These objecrs are not isntantiated using new keyoword. Otherwise has much the same capabilities"
				+ "as other classes. "
				
				+ "The fact that enum defines a class gives powers to the Java enumeration that enumerations in other languages simply do not have. "
				
				+ "Thus, when you define a constructor for an enum, the constructor is called when each enumeration constant is created. Also, each enumeration constant has "
				+ "its own copy of any instance variables defined by the enumeration."
				
				+ "Here we should note that each enum constant has the copy of the_value instant variable."
				
				+ "This is POWERFUL concept, whicb is only available when enums are implemented as classes, as java does."
				+ "Enum can have one constructor or overloaded constructors."
			);
	}
	
	public void the_method_1() {
		@SuppressWarnings("unused")
		the_enum_constructor_example the_varaible;
		System.out.println("The value passed in constructor of object 1: " + the_enum_constructor_example.object_1.get_values());
		// as we want to call the get_value() on object we should need object so we need a class and dot operator then the class name and the get_method().
		
		// displaying all the objects 
		for(the_enum_constructor_example the_e: the_enum_constructor_example.values()) {
			System.out.println("constructor: " + the_e + " and constructor values: " + the_e.get_values());
		}
	}
}

/* default values of enum constant*/
enum Def_values_of_e_constant {
	Jonathan(10), GoldenDel(9), RedDel, Winesap(15), Cortland(8);

	private int price; // price of each apple
	// Constructor
	Def_values_of_e_constant(int p) {
		price = p;
	}

	// Overloaded constructor
	Def_values_of_e_constant() {
		price = -1;
	}
	
	// method 
	int getPrice() {
		return price;
	}
}

/* Important key points */
class Imporatant_keypoints_of_enum {
	void information() {
		System.out.println(""
				+ "Note: "
				+ " - First, an enumeration can’t inherit another class. "
				+ " - Second, an enum cannot be a superclass. This means that an enum can’t be extended. Otherwise, enum acts much like any other class type. The key is to "
				+ "	  remember that each of the enumeration constants is an object of the class in which it is defined."
			);
	}
}

/* Enumerations inhert form enum: */
class Enumerations {
	void the_method() {
		System.out.println(""
				+ "We cannot inhert a suoer class when declared an enum, all enumerations automatically inherit one: i.e java.lang.Enum; class."
				+ "This class defines several methods that are available for use by all enumerations."
				
				+ "method 1: ordinal() "
				+ "final int ordinal() value of ordinal starts with 0. that means ordinal value of first object in enum body i=will have the ordinal value of 0 and then 1 and "
				+ "soon."
				
				+ "method 2: compareTo()"
				+ "final int compareTo(enum_type e) we can compare two constants of same enumeration by using compareTo()."
				+ " - enum-type is the type of the enumeration, and "
				+ " - e is the constant being compared to the invoking constant. Note: both should be belong to same enumeration "
				+ "Note: Java says the left side of the assigment should be a variable. so donot use the = sign when using compareTo()."
				+ 		 "you can use the rational operator == "
				
				+ "Outputs: "
				+ "If invoking constant has less oridinal value than type of enumeration: result is -ve(NEGATIVE)."
				+ "If invoking cosntant and the type of enumeration have same ordinal value: result is 0(ZERO)"
				+ "If invoking constant has high oridinal value than type of enumeration: result: +ve (POSITIVE)"
				
				+ "method 3: equals()"
				+ "equals() override the equals defined by object. i.e enum constants used to compare an enumeration constant to any object, those two objects wull only be equal if they"
				+ "both refer to same constant, within the same enumeration. Having ordinal values is common will not cause equals() to return true. "
				
			);
	}
}

enum Example_of_java_lang_Enum_methods_enum {
	enum_obj_1, enum_obj_2, enum_obj_3
}

class Example_of_java_lang_Enum_methods {
	public static void example_method_1() {
		@SuppressWarnings("unused")
		Example_of_java_lang_Enum_methods_enum the_v_1, the_v_2, the_v_3;
		System.out.println("The ordinal values of the variable: ");
		// final int ordinal()
		for(Example_of_java_lang_Enum_methods_enum the_e: Example_of_java_lang_Enum_methods_enum.values()) 
			System.out.println("Printing the values using values(): " + the_e + "\nOrdinal values: " + the_e.ordinal());
		
		the_v_1 = Example_of_java_lang_Enum_methods_enum.enum_obj_1;
		the_v_2 = Example_of_java_lang_Enum_methods_enum.enum_obj_2;
		the_v_3 = Example_of_java_lang_Enum_methods_enum.enum_obj_3;
		System.out.println();
		System.out.println("Using compareTo(): ");
		if(the_v_1.compareTo(the_v_2) < 0) {
			System.out.println(the_v_1 + " comes before " + the_v_2);
		} 
		if(the_v_1.compareTo(the_v_2) > 0) {
			System.out.println(the_v_1 + " comes before " + the_v_2);
		}
		if(the_v_1.compareTo(the_v_1) == 0) {
			System.out.println(the_v_1 + " == " + the_v_1);
		}
	}
}

/* Another example of enumeration: */
enum chap_9_example_code_redone__enum {
	NO, YES, MAYBE, LATER, SOON, NEVER
}
class chap_9_example_code_redone__class_1 {
	static Random the_rand = new Random();
	static chap_9_example_code_redone__enum the_method() { // method of enum classs.
		int probability = (int)(100 * the_rand.nextDouble());
		if (probability < 50) 
			return chap_9_example_code_redone__enum.NO;
		else if (probability < 60) 
			return chap_9_example_code_redone__enum.YES;
		else if (probability < 70)
			return chap_9_example_code_redone__enum.LATER;
		else if (probability < 80)
			return chap_9_example_code_redone__enum.SOON;
		else if (probability < 90)
			return chap_9_example_code_redone__enum.MAYBE;
		else 
			return chap_9_example_code_redone__enum.NEVER;
	}
}

class chap_9_example_code_redone__class_2 {
	static void the_method_1(chap_9_example_code_redone__enum the_var_enum) {
		switch(the_var_enum) {
		case NO:
			System.out.println("NO");
			break;
		case YES:
			System.out.println("YES");
			break;
		case MAYBE:
			System.out.println("MAYBE");
			break;
		case LATER:
			System.out.println("LATER");
			break;
		case SOON:
			System.out.println("SOON");
			break;
		case NEVER:
			System.out.println("NEVER");
			break;
		default:
			System.out.println("Invalid sorry");
			break;
		}
	}
}
class chap_9_example_code_redone__the_method {
	public static void the_main() {
		chap_9_example_code_redone__class_2.the_method_1(chap_9_example_code_redone__class_1.the_method()); // the_method() is of type enum class "chap_9_example_code_redone__enum"
		chap_9_example_code_redone__class_2.the_method_1(chap_9_example_code_redone__class_1.the_method());
		chap_9_example_code_redone__class_2.the_method_1(chap_9_example_code_redone__class_1.the_method());
		chap_9_example_code_redone__class_2.the_method_1(chap_9_example_code_redone__class_1.the_method());
	}
}

/* Type wrappers */
class What_are_theWrappers_mean {
	public void info() {
		System.out.println(""
				+ "Primitive data tyoe are the basic data types that are supported by java. These primitive data types reduce the overhead and increasse the performance."
				+ "Note: Primitive data types are not objects. And thty do not inhert Object"
				+ "We can use objects as primitive data types. This cause overhead and decreasse the performance. But there are times: "
				+ "1. we cannot pass a primitive data type by reference to method. "
				+ "2. Many of the standard data structures implemented by java operate on objects. "
				+ "In the above case we cannot use primitive data types."
				
				+ "To handle this situaton java provides type-wrapppers These are classes that encapsulate a primitive type within an object."	
			);
	}
	void these_are_type_wrappers() {
		System.out.println(""
				+ "Double, Integer, Character, Long, Short, Byte, Boolean and Float"
				+ "These wrapper classes provide array of method that alo=low ypu to fully integrate the primitive type in to java's object heirarchy."
				
				+ "Character class: "
				+ "constructors: Character(char ch) " + "ch specifies the character that will be wrapped by the Character object being created"
				+ "methods: char charValue() - this returns encapsulated object."
				+ "charValue is used to obtain the char value contained in a Character object, call charValue( ). "
				
				+ "Boolean class: "
				+ "constructors: 1. Boolean(boolean boolValue) 		2.Boolean(String boolString) "
				+ "in 1st constructir the boolean values an be true or false. " + " In the 2nd boolString constains string we can pass value in string either true or false "
						+ "															that to in upper or lower case, then the Boolean object will be true."
				+ "methods: boolean booleanValue() : this is used to obtain the boolean value from boolean object."
						
				+ "Number type wrapper: "
				+ "Byte, Short, Integer, Long, Float, and Double these are most commonly used numeric type wrappers."
				+ "All type of numeric wrappers inherit the abstract class Number. This Number declares methods: "
				+ "constructors: 1. Integer(int num)  				2. Integer(String str) "
				+ "					- num is integer and 			   - str is a string representation of that value. If the string value is not number then NumberFormatException is thrown."
				
				+ "All of the type wrappers override toString().  It returns the human-readable form of the value contained within the wrapper. This allows you to output the value by "
				+ "passing a type wrapper object to println( ), for example, without having to convert it into its primitive type. "
				
				+ "methods: "
				+ "byte byteValue( ) "
				+ "double doubleValue( ) "
				+ "float floatValue( ) "
				+ "int intValue( ) "
				+ "long longValue( ) "
				+ "short shortValue( )"
				+ "Explantion: 			doubleValue( ) returns the value of an object as a double, floatValue( ) returns the value as a float, and so on. These methods are "
				+ "						implemented by each of the numeric type wrappers. "
			);
	}
}

class TypeWrapper_example {
	@SuppressWarnings("removal")
	static void the_method() {
		/* The process of encapsulating a value within an object is called boxing. Thus, in the program, this line boxes the value 100 into an Integer: */
		Integer the_Integer_object = new Integer(100); // boxing 
		
		/* The process of extracting a value from a type wrapper is called unboxing. For example, the program unboxes the value in iOb with this statement */
		int the_int_object = the_Integer_object.intValue(); // unboxing 
		System.out.println(the_int_object + " " + the_Integer_object);
		
		System.out.println(""
				+ "The same general procedure used by the preceding program to box and unbox values has been employed since the original version of Java. However, with the "
				+ "release of JDK 5, Java fundamentally improved on this through the addition of autoboxing, described next."
			);
		
		System.out.println("The constructor Integer(int) has been deprecated since version 9 and marked for removal.");
	}
}

/* Autoboxing: same but simple process. */
class Autoboxing_simple_process {
	void info() {
		System.out.println(""
				+ "In JDK 5 java added 2 features called autoboxing and auto-unboxing."
				+ "Autoboxing is the process by which a primitive type is automatically encapsulated (boxed) into its equivalent type wrapper whenever an object of that type "
				+ "is needed. "
				
				+ "Benifites: "
				+ " - No need to explicitly construct an object. "
				+ " - Auto-unboxing is the process by which the value of a boxed object is automatically extracted (unboxed) from a type wrapper when its value is needed."
				+ " - There is no need to call a method such as intValue( ) or doubleValue( )."
				+ " - streamlines the coding of several algorithms, removing the tedium of manually boxing and unboxing values. "
				+ " - It also helps prevent errors. "
				+ " - Moreover, it is very important to generics, which operates only on objects"
			);
	}
}

class Autoboxing_simple_process_example {
	public static void the_method() {
		Integer the_integer_object = 100; // autoboxing: java does all work
		int the_int_var = the_integer_object; // unboxing
		System.out.println(the_int_var + " " + the_integer_object);
		// result will be same when we use the intValue method this is simplified
		
		/* here: Notice that no object is explicitly created through the use of new. Java handles this for you, automatically. To unbox an object, simply assign that object 
		   reference to a primitive-type variable.	*/
	}
}

/* Autoboxing and methods */
class Auto_boxing_methods {
	void info() {
		System.out.println(""
				+ "autoboxing automatically occurs whenever a primitive type must be converted into an object; auto-unboxing takes place whenever an object must be converted "
				+ "into a primitive type. "
				
				+ "Thus, autoboxing/unboxing might occur when an argument is passed to a method, or when a value is returned by a method."
			);
	}
}

class Example_autoboxing {
	static int auto_boxing_example_1(Integer the_Int) {
		return the_Int; // auto-unboxing to int 
	}
	
	static void auto_boxing_example_2 () {
		Integer TheInt = auto_boxing_example_1(100);
		System.out.println(TheInt); // 100 
		// the above sysout(TheInt) this is also autoboxed.	
	}
	public void the_explanation() {
		System.out.println(""
				+ "In the program, notice that auto_boxing_example_1() specifies an Integer parameter and returns an int result. Inside auto_boxing_example_2(), "
				+ "auto_boxing_example_1( ) is passed the value 100. Because auto_boxing_example_1( ) is expecting an Integer, this value is automatically boxed. "
				+ "Then, m( ) returns the int equivalent of its argument. This causes v to be auto-unboxed. "
				+ "Next, this int value is assigned to iOb in main( ), which causes the int return value to be autoboxed."
			);
	}
}

/* Autoboxing/Unboxing occurs in expressions */
class AutoBoxing_anf_Unboxing_in_expressions {
	public void Ab_and_Aub_in_expressions() {
		System.out.println(""
				+ "Autoboxing and Auto-unboxing occurs conversion 1. into object 	2. from object (i.e into int)"
				+ "This applies to expressions, within an expression, a numeric object os automatically unboxed."
				+ "This outcome of the expression is reboxed, if neccessary."
			);
	}
	
	public static void Ab_and_Aub_in_expressions_example() {
		@SuppressWarnings("unused")
		Integer the_Int_1, the_Int_2, the_Int_3;
		int the_int_1; // primitive type
		the_Int_1 = 100;
		System.out.println("The Int 1 value: " + the_Int_1);
		
		// using increament operation 
		++the_Int_1;
		System.out.println("The value of Int 1 after incrementing: " + the_Int_1);
		
		// using expression again
		the_Int_2 = the_Int_1 + (the_Int_1 / 3); // the_Int_2 is not a primitive type
		System.out.println("The value of Int 2 after sum: " + the_Int_2 + "    (This is a boxed. Cause the_Int_2 is a object)");
		
		// doing the same sum again: 
		the_int_1 = the_Int_1 + (the_Int_1 / 3);
		System.out.println("The value of int 1 (primitive) : " + the_int_1 + "   (Here this is not boxed. because assigned to int i.e primitive.)");
	}
	
	void explanation() {
		System.out.println(""
				+ "When increment is done unboxing is done and again gpt boxed.");
	}
	
	void Benifits_of_AutoBoxing_and_AutoUnboxing() {
		System.out.println(""
				+ "1. Mixing different type of numeric objects in an expression. "
				+ "   Once the values are unboxed, the standard type promotions and conversion are applied for example adding Integer and Double dont require type conversion to "
				+ "	  store and add."
			);
		
		System.out.println(""
				+ "These objects are used inside a switch condition."
				+ "Because of autoboxing/unboxing, using numeric objects in an expression is both intuitive and easy"
			);
	}
	
	void benfit_type_conversion_example() {
		Integer the_Int = 100;
		Double the_Double = 10.9;
		
		the_Double = the_Double + the_Int; // this wont work: the_Int = the_Double + the_Int;
		System.out.println("The value: " + the_Double); // result is stored inside the the_Double object.
	}
	
	void Benifit_number_2_object_used_in_switch() {
		Integer the_Int_obj = 2;
		switch(the_Int_obj) { // here the the_Int_obj is unboxed and the value is obtained 
		case 1:
			System.out.println("One");
			break;
		case 2:
			System.out.println("Two");
			break;
		default:
			System.out.println("error");
			break;
		}
	}
}

/* Autoboxing and Unboxing in Boolean and Character */
class AutoBoxing_and_Unboxing_in_Boolean_and_Character {
	static void info() {
		System.out.println(""
				+ "The benfit of the autoboxing and unboxing is Boolean object is used inside the if condition."
				+ "Because of autoboxing and unboxing the Boolean object are also used inside te loops like for, do-while and while."
			);
	}
	
	Boolean the_Bool = true;
	void AUtoBox_and_Unbox() {
		if(the_Bool) // conditional expression icontrols an if should be boolean (primitive boolean)
			System.out.println("Hello.");
		
	}
	
	static Boolean the_boolean = true;
	static void Bool_object_inside_the_loops() {
		System.out.println("While loop: ");
		while(the_boolean) {
			System.out.println("Hello");
			break;
		}
		
		System.out.println();
		
		System.out.println("do while loop: ");
		do {
			System.out.println("Hello");
			break;
		} while (the_boolean);
		
		System.out.println();
		
		System.out.println("for loop: ");
		for(int i = 5; the_boolean; i--) {
			if (i == 5) {
				System.out.println("value of i: " + i);
				break;
			}
		}
		
		// method call: AutoBoxing_and_Unboxing_in_Boolean_and_Character.Bool_object_inside_the_loops()
	}
	
	Character the_Char = 'a';
	void benifit_of_Auto_box_and_unbox() {
		char the_char = the_Char; // unboxing done
		System.out.println("The value of the char: " + the_char);
	}
}

/* Autoboxing and Unboxing helps to prevent errors */
class Auto_boxing_and_Unboxing_Prevent_errors {
	static void Prventing_errors() {
		Integer the_Int_obj = 1000;
		int the_int_var = the_Int_obj.byteValue(); // unboxing happend 
		System.out.println("The value: " + the_int_var);  // this returns integer -24
		
		// If the the_Int_obj equals to 100 the returned value will also be 100 
	}
	
	static void info() {
		System.out.println(""
				+ "Because the autoboxing will always creates object, and auto-unboxing always produces the proper value, there is no way to process wrong information."
				
				+ "In the rare instances where you want a type different than that produced by the automated process, you can still manually box and unbox values. Of "
				+ "course, the benefits of autoboxing/unboxing are lost. In general, new code should employ autoboxing/unboxing. It is the way that modern Java code will "
				+ "be written."
			);
	}
}

/* A word of warning */
class Exclusive_use_of_type_wrapers_can_cause_unwanted_overhead_example {
	void information() {
		System.out.println(""
				+ "In general, you should restrict your use of the type wrappers to only those cases in which an object representation of a primitive type is required. "
				+ "Autoboxing/unboxing was not added to Java as a “back door” way of eliminating the primitive types");
	}
	void exclusive_use_of_type_wrappers() {
		System.out.println("If we use these type wrappers extensively and abandon the use of primitives where primitives are suffiecent. Can cause unwanted overhead.");
		Double the_D_1, the_D_2, the_D_3;
		the_D_1 = 2.0;
		the_D_2 = 3.0;
		the_D_3 = Math.sqrt(the_D_1*the_D_1 + the_D_2*the_D_2);
		System.out.println("The Hypoteneuse: " + the_D_3); System.out.println();
		System.out.println(""
				+ "This is far less efficient than the equivalent code written using the primitive type double."
				+ "The reason is that each autobox and auto-unbox adds overhead that is not present if the primitive type is used."
			);
	}
}

public class Enumarations_java {
	public static void main(String[] args) {
	}
}
