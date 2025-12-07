import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;


import com.sun.deploy.util.StringUtils;
import com.sun.javafx.css.Rule;
import mypackage.odrlEntities.*;

import javax.xml.bind.JAXBException;


public class Main {
    public static void main(String[] args) throws JAXBException {


        String[] userInput = new String[2]; //String array gia tin apothikeusi tou data asset kai twn privacy preferences

        Scanner scanner = new Scanner(System.in); // User Input

        System.out.println("Enter data asset:");
        userInput[0] = scanner.nextLine();

        System.out.println("Enter privacy preferences");  // To input tha klisei me "enter"

        List<String> preferencesList = new ArrayList<>();

        String PrivacyPreference;


        while (!(PrivacyPreference = scanner.nextLine()).isEmpty()) {    // Oso o xristis eisagei kati diaforetiko tou kenou ginetai to loop
            preferencesList.add(PrivacyPreference);
        }

        userInput[1] = preferencesList.toString();// toString() tha epistrepsei mia String anaparastasi tis List vazontas [] kai komma anamesa sta stoixeia

        List<String> odrlElements = UserPreferencesToODRL(userInput[1].split(","));

        System.out.println("Data asset:" + userInput[0]);

        //System.out.println(odrlElements);


    }

        private static List<String> UserPreferencesToODRL (String[]userPreferences) throws JAXBException {
            List<String> odrlElements = new ArrayList<>();  //Lista gia tin apothikeusi twn ODRL Elements
            for (String userPreference : userPreferences) { //for-each loop gia kathe preference
                String odrlElement = createConstraint(userPreference); //Dimiourgia ODRL Element apo to kathe preference
                if (odrlElement != null) {  // An to element den einai adeio
                    odrlElements.add(odrlElement);
                }
            }
            return odrlElements;  //Epistrefei tin lista me ta ODRL Elements
        }



        private static String createConstraint (String userPreference) throws JAXBException {
            // Metatrepw se lowercase gia na anagnwristei to input tou xristi opws kai an dothei
            String lowercasePreference = userPreference.toLowerCase();


            if (lowercasePreference.contains("if")) { //ELegxos an iparxei to if pou tha leitourgisei ws diaxwristis
                int index = lowercasePreference.indexOf("if"); //Vazei sto index tin thesi tou protou xaraktira tou "if"
                String RuleType = lowercasePreference.substring(0, index); //Action meros apo tin thesi 0 mexri to index (if)
                String refinement = lowercasePreference.substring(index + 2); //Refinement meros apo thesi tou if kai mia thesi meta (gia to keno meta)
                RuleType=RuleType.substring(1);


                String[] parts = RuleType.split(" ");
                String second = parts.length > 1 ? parts[1] : parts[0];



                int equal = refinement.lastIndexOf("=");
                int colon = refinement.lastIndexOf(":");
                int lessthan = refinement.lastIndexOf("<");
                int greaterthan = refinement.lastIndexOf(">");
                int notequal = refinement.lastIndexOf("!=");


                if (equal != -1 || colon != -1 || lessthan != -1 || greaterthan != -1 || notequal != -1) {    //An vrethike ena apo auta
                    int operatorIndex;
                    String operator;

                    if (equal != -1) {     //Vrethike to "="
                        operator = "=";
                        operatorIndex = equal;
                    } else if (colon != -1) {   //Omoiws
                        operator = ":";
                        operatorIndex = colon;
                    } else if (lessthan != -1) {
                        operator = "<";
                        operatorIndex = lessthan;
                    } else if (greaterthan != -1) {
                        operator = ">";
                        operatorIndex = greaterthan;

                    } else {
                        operator = "!=";
                        operatorIndex = notequal;
                    }


                    if (operatorIndex != -1) { //Vrethike ena apo ta panw ara iparxei constraint kai dimiourgeitai analoga
                        String leftOperand = refinement.substring(0, operatorIndex); //leftOperand apo tin thesi 0 mexri to operatorIndex
                        String rightOperand = refinement.substring(operatorIndex + 1); //rightOperand apo tin thesi tou operatorIndex kai mia thesi meta
                        if(rightOperand.contains("]")) {
                            rightOperand = rightOperand.substring(0, rightOperand.length() - 1).trim();
                        }

                        Constraint constraint = new Constraint();
                        List<String> lefts = new ArrayList<>();
                        lefts.add(leftOperand);
                        List<String> rights = new ArrayList<>();
                        rights.add(rightOperand);
                        constraint.setLeftOperand(lefts);
                        constraint.setRightOperand(rights);
                        constraint.setOperator(operator);
                        constraint.setRuleType(second);


                        return PermissionProhibitionDuty(RuleType, constraint,second);

                    }

                }

            }


            return null;


        }

        private static String PermissionProhibitionDuty (String RuleType, Constraint constraint, String second) throws JAXBException {
            if (RuleType.contains("permit") || RuleType.contains("allow") || RuleType.contains("access")) {

                ObjectFactory factory= new ObjectFactory();
                Permission permission = factory.createPermission();
                permission.setConstraint(constraint);
                String rootElementName= "Permission";
                return Serialization.convertToXML(permission, rootElementName,second);

            } else if (RuleType.contains("prohibit") || RuleType.contains("deny") || RuleType.contains("restrict")) {
                ObjectFactory factory= new ObjectFactory();
                Prohibition prohibition = factory.createProhibition();
                prohibition.setConstraint(constraint);
                String rootElementName="Prohibition";
                return Serialization.convertToXML(prohibition, rootElementName,second);
            } else if (RuleType.contains("do") || RuleType.contains("require") || RuleType.contains("must")) {
                ObjectFactory factory= new ObjectFactory();
                Duty duty = factory.createDuty();
                duty.setConstraint(constraint);
                String rootElementName="Duty";
                return Serialization.convertToXML(duty, rootElementName,second);

            }

            return null;
        }


    }






























