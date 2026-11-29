
//package parser;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import java.util.List;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class Parser{

    /**
      * @param args
      */
    private static List<Component> ComponentArray = new ArrayList<Component>();
    private static List<EvaluatorDetail> EvalArray = new ArrayList<EvaluatorDetail>();

    private static Component getComponent(Element comp) {

        // for each <Compnent> element get type, name, RefersTo and
        // AttributeArray

        String AttributeName = null;
        String DataType = null;
        String Value = null;
        String RefersTo = null;
        String ComponentType = comp.getAttribute("eSuperTypes").split("//")[1];
        String ComponentName= comp.getAttribute("name");
        // if (comp.hasAttribute("Refersto"))
        RefersTo = comp.getAttribute("Refersto");

        // retrieve the children nodes of the Task

        NodeList taskchildren = comp.getElementsByTagName("eClassifiers");

        if (taskchildren != null && taskchildren.getLength() > 0) {
            for (int i = 0; i < taskchildren.getLength(); i++) {

                // get the Component element
                Element elm = (Element) taskchildren.item(i);

                // get the Component object
                Component taskchilcomp = getComponent(elm);

                // add it to list
                ComponentArray.add(taskchilcomp);

            }
        }

        // retrieve the children nodes of the Component

        NodeList children = comp.getElementsByTagName("eStructuralFeatures");

        // create a new component
        Component newcomponent = new Component();

        // iterate through the children and parse their information
        if (children != null && children.getLength() > 0) {
            for (int i = 0; i < children.getLength(); i++) {

                // if(children.item(i).getLocalName()!=null){
                Element attribute = (Element) children.item(i);

                AttributeName = attribute.getAttribute("name");
                DataType= attribute.getAttribute("eType").split("//")[2].split("E")[1];
                Value = attribute.getAttribute("value");

                Attribute newattribute = new Attribute();
                newattribute.AttributeName = AttributeName;

                if(DataType.equals("Int"))
                    DataType= new String("Integer");
                newattribute.DataType= DataType;
                newattribute.Value = Value;

                newcomponent.AttributeArray.add(newattribute);

                // }

            }
        }

        // Create a new Component with the value read from the xml nodes

        newcomponent.ComponentType = ComponentType;
        newcomponent.ComponentName= ComponentName;
        newcomponent.RefersTo = RefersTo;

        return newcomponent;
    }

    public void UbiCompToMUSICconverter(String fileaddress) {
        // TODOAuto-generated method stub

        // TODOAuto-generated method stub

        try {
            // instantiating aDOM implementation
            DocumentBuilderFactory factory = DocumentBuilderFactory
            .newInstance();
            // create a document loader
            DocumentBuilder loader = factory.newDocumentBuilder();

            // loading aDOM tree
            Document document = loader
            .parse(fileaddress);
            // Retrieve the root element
            Element tree = document.getDocumentElement();

            // get a node list of the Components in the xml
            NodeList nl = tree.getElementsByTagName("eClassifiers");

            // iterate through the xml tree, parse the information and build a
            // Component Array

            if (nl != null && nl.getLength() > 0) {
                for (int i = 0; i < nl.getLength(); i++) {

                    // get the Component element
                    Element elm = (Element) nl.item(i);
                    Component comp = new Component();
                    if (elm.getAttribute("eSuperTypes").split("//")[1].equals("Task")||elm.getAttribute("eSuperTypes").split("//")[1].equals("Trigger")||elm.getAttribute("eSuperTypes").split("//")[1].equals("Condition")) {
                        // get the Component object
                        comp= getComponent(elm);
                        // add it to list
                        ComponentArray.add(comp);
                    }

                }
            }

            // Iterate through the ComponentArray and Print the elements

            System.out.println("Iterating through ArrayList elements...");
            for (int i = 0; i < ComponentArray.size(); i++) {
                System.out.println(i);
                System.out.println(ComponentArray.get(i).ComponentName);
                System.out.println(ComponentArray.get(i).ComponentType);
                System.out.println(ComponentArray.get(i).RefersTo);
                for (int j = 0; j < ComponentArray.get(i).AttributeArray.size(); j++) {
                    System.out.println(ComponentArray.get(i).AttributeArray
                            .get(j).AttributeName);
                    System.out.println(ComponentArray.get(i).AttributeArray
                            .get(j).DataType);
                    System.out.println(ComponentArray.get(i).AttributeArray
                            .get(j).Value);
                }
            }

            // Generate the Music Code using the parsed UbiCompforAll notation
            MusicCodeGenerator();

            /*
              * ClassName = tree.getTagName();
              *
              * NodeList nlist = tree.getChildNodes(); for (int i = 0; i <
              * nlist.getLength(); i++) { System.out.println("value of node " + i
              * + " " + nlist.item(i).getAttributes()); }
              */

            // create a class file with the name of the root element of the tree

            /*
              * FileOutputStream out = new FileOutputStream(ClassName+".java");
              *
              * PrintStream p = new PrintStream (out);
              *
              * p.println("public class "+ClassName+
              * "{public static void main(String args[]){System.out.println(\"hi\");}}"
              * );
              *
              * p.close();
              */

        } catch (ParserConfigurationException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();

        } catch (SAXException e) {
            e.printStackTrace();
        } catch (FactoryConfigurationError e) {
            e.printStackTrace();
        }

    }

    private static void MusicCodeGenerator() throws FileNotFoundException {

        String CompositionName= null;

        for (int j = 0; j < ComponentArray.size(); j++) {
            if (ComponentArray.get(j).ComponentType.equals("Task")) {
                CompositionName= ComponentArray.get(j).ComponentName;
                System.out.println(ComponentArray.get(j).ComponentName);
            }
        }

        // create a class file with the name of the root element of the tree

        FileOutputStream out = new FileOutputStream(CompositionName + ".java");

        PrintStream p = new PrintStream(out);

        p.println("/**");
        p.println("* The MUSIC project (Contract No. IST-035166) is an Integrated Project (IP)");
        p.println("* within the 6th Framework Programme, Priority 2.5.5 (Software and Services).");
        p.println("*");
        p.println("* More information about the project is available at: http://www.ist-music.eu");
        p.println("*");
        p.println("* This library is free software; you can redistribute it and/or");
        p.println("* modify it under the terms of the GNU Lesser General Public");
        p.println("* License as published by the Free Software Foundation; either");
        p.println("* version 2.1 of the License, or (at your option) any later version.");
        p.println("*");
        p.println("* This library is distributed in the hope that it will be useful,");
        p.println(" * but WITHOUT ANY WARRANTY; without even the implied warranty of");
        p.println("* MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the");
        p.println("* GNU Lesser General Public License for more details.");
        p.println("*");
        p.println("* You should have received a copy of the GNU Lesser General");
        p.println("* Public License along with this library; if not, write to the");
        p.println("* Free Software Foundation, Inc., 59 Temple Place, Suite 330,");
        p.println("* Boston, MA 02111-1307 USA");
        p.println("*/");
        p.println("\n");

        p.println("// TODO: package name generation/checking");
        if (CompositionName != null)
            p.println("package org.istmusic.UbiCompServiceComp."
                    + CompositionName.toLowerCase() + ";");
        p.println("\n");

        p.println("import org.istmusic.mw.model.*;");
        p.println("import org.istmusic.mw.model.property.*;");
        p.println("import org.istmusic.mw.resources.impl.descriptors.ResourceVocabulary;");
        p.println("import java.util.HashMap;");
        p.println("import java.util.Map;");
        p.println("import java.util.Vector;");
        p.println("\n");
        p.println("\n");

        p.println("/**");
        p.println("* This class implements the Hierarchical bundle");
        p.println("* <p/>");

        DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        Date date = new Date();
        p.println("* Date: " + dateFormat.format(date));

        Calendar now = Calendar.getInstance();
        p.println("* Time: " + now.get(Calendar.HOUR_OF_DAY) + ":"
                + now.get(Calendar.MINUTE) + ":" + now.get(Calendar.SECOND));
        p.println("*");
        p.println("* @author UbiCompToMusic Transformation Tool");
        p.println("*/");
        p.println("\n");

        p.println("public class " + CompositionName + " implements IBundle {");

        long number = (long) Math.floor(Math.random() * 9000000000000L) + 1000000000000L;
        p.println("\t private static final long serialVersionUID = " + number
                + "L;");

        p.println("\n");

        p.println("// Type Names");
        p.println("private static MusicName "
                + CompositionName
                + "App = MusicName.nameFromString(\"/type/org.istmusic.UbiCompServiceComp."
                + CompositionName + "/" + CompositionName+ "App\");");
        for (int i = 0; i < ComponentArray.size(); i++) {
            if (ComponentArray.get(i).ComponentType.equals("ConditionalStep")
                    || ComponentArray.get(i).ComponentType.equals("Step")
                    || ComponentArray.get(i).ComponentType.equals("Query")) {
                p.println("private static MusicName "
                        + ComponentArray.get(i).ComponentName
                        + "_Type = MusicName.nameFromString(\"/type/org.istmusic.UbiCompServiceComp."
                        + CompositionName+ "/"
                        + ComponentArray.get(i).ComponentName+ "_Type\");");
            }
        }

        p.println("// Names");
        p.println("private static String Composite" + CompositionName
                + "_Name= \"Composite" + CompositionName+ "\";");
        for (int i = 0; i < ComponentArray.size(); i++) {
            if (ComponentArray.get(i).ComponentType.equals("ConditionalStep")
                    || ComponentArray.get(i).ComponentType.equals("Step")
                    || ComponentArray.get(i).ComponentType.equals("Query")) {
                p.println("private static String "
                        + ComponentArray.get(i).ComponentName+ "_Name= \""
                        + ComponentArray.get(i).ComponentName+ "\";");
            }
        }
        p.println("\n");

        p.println("//get application types");
        p.println("public ApplicationType[] getApplicationTypes(){");
        p.println("\n\t ApplicationType appType_0 = new ApplicationType("
                + CompositionName + "App, null);");
        p.println("\n\t ApplicationType[] appTypes = new ApplicationType[] {");
        p.println("\t\t appType_0");
        p.println("\t};");
        p.println("\t return appTypes;");
        p.println("}");

        p.println("//get component types");
        p.println("public ComponentType[] getComponentTypes(){");
        int compno = 0;
        for (int i = 0; i < ComponentArray.size(); i++) {
            if (ComponentArray.get(i).ComponentType.equals("ConditionalStep")
                    || ComponentArray.get(i).ComponentType.equals("Step")
                    || ComponentArray.get(i).ComponentType.equals("Query")) {
                p.println("\n\t ComponentType compType_" + compno
                        + " = new ComponentType("
                        + ComponentArray.get(i).ComponentName+ "_Type, null);");
                compno++;
            }
        }
        p.println("\n\t ComponentType[] compTypes = new ComponentType[] {");
        for (int i = 0; i < compno; i++)
            p.println("\t\t compType_" + i + ",");
        p.println("\t };");
        p.println("\t return compTypes;");
        p.println("}");

        p.println("//Create and install plans");
        p.println("private AtomicPlan[] getAtomicPlans(){");
        int noofatplans = 0;
        for (int m= 0; m< ComponentArray.size(); m++) {
            if (ComponentArray.get(m).ComponentType.equals("ConditionalStep")
                    || ComponentArray.get(m).ComponentType
                    .equals("ConditionalQuery"))
                noofatplans++;

        }

        p.println("\t AtomicPlan[] ATOMIC_PLANS= new AtomicPlan["
                + noofatplans + "];");

        int counter = 0;
        for (int i = 0; i < ComponentArray.size(); i++) {
            if (ComponentArray.get(i).ComponentType.equals("ConditionalStep")
                    || ComponentArray.get(i).ComponentType
                    .equals("ConditionalQuery")) {
                p.println("\n\t String[] contextDep_" + counter + " = {");

                if (ComponentArray.get(i).RefersTo != null) {
                    p.println("\t\t new String (\"http://www.ist-music.eu/Ontology_v0_1.xml#Thing.Concept.Entity."
                            + ComponentArray.get(i).RefersTo
                            + ";http://www.ist-music.eu/Ontology_v0_1.xml#Thing.Concept.Scope."
                            + ComponentArray.get(i).RefersTo + "\")");
                    p.println("\t };");

                    p.println("\t ATOMIC_PLANS[" + counter
                            + "] = new AtomicPlan("
                            + ComponentArray.get(i).ComponentName+ "_Name, "
                            + ComponentArray.get(i).ComponentName+ "_Type, "
                            + ComponentArray.get(i).ComponentName
                            + ".class.getName(), contextDep_" + counter + ");");
                    p.println("\n\t {");
                    p.println("\t\t Map propertyMap = myCreateMap(");

                    int j;
                    int index = 0;
                    for (j = 0; j < ComponentArray.size(); j++) {
                        if (ComponentArray.get(j).ComponentName
                                .equals(ComponentArray.get(i).RefersTo)) {
                            // p.println("\t\t\t new String[]{\""+
                            // ComponentArray.get(j).AttributeArray.get(0).AttributeName
                            // + "\"},");
                            index = j;

                        }

                    }
                    // p.println("\t\t\t\t new Object[]{");

                    int flag = 0;
                    String temp[] = null;
                    EvaluatorDetail evaldet = new EvaluatorDetail();

                    if (ComponentArray.get(index).AttributeArray.get(0).Value
                            .contains(",p,")) {

                        temp = ComponentArray.get(index).AttributeArray.get(0).Value
                        .split(",p,");
                        evaldet.operator = new String("+");
                    } else if (ComponentArray.get(index).AttributeArray.get(0).Value
                            .contains(",s,")) {

                        temp = ComponentArray.get(index).AttributeArray.get(0).Value
                        .split(",s,");
                        evaldet.operator = new String("-");
                    } else if (ComponentArray.get(index).AttributeArray.get(0).Value
                            .contains(",d,")) {

                        temp = ComponentArray.get(index).AttributeArray.get(0).Value
                        .split(",d,");
                        evaldet.operator = new String("/");
                    } else if (ComponentArray.get(index).AttributeArray.get(0).Value
                            .contains(",m,")) {

                        temp = ComponentArray.get(index).AttributeArray.get(0).Value
                        .split(",m,");
                        evaldet.operator = new String("*");
                    } else if (ComponentArray.get(index).AttributeArray.get(0).Value
                            .contains(",g,")) {

                        temp = ComponentArray.get(index).AttributeArray.get(0).Value
                        .split(",g,");
                        evaldet.operator = new String(">");
                    } else if (ComponentArray.get(index).AttributeArray.get(0).Value
                            .contains(",ge,")) {

                        temp = ComponentArray.get(index).AttributeArray.get(0).Value
                        .split(",ge,");
                        evaldet.operator = new String(">=");
                    } else if (ComponentArray.get(index).AttributeArray.get(0).Value
                            .contains(",l,")) {

                        temp = ComponentArray.get(index).AttributeArray.get(0).Value
                        .split(",l,");
                        evaldet.operator = new String("<");
                    } else if (ComponentArray.get(index).AttributeArray.get(0).Value
                            .contains(",le,")) {

                        temp = ComponentArray.get(index).AttributeArray.get(0).Value
                        .split(",le,");
                        evaldet.operator = new String("<=");
                    }

                    else if (ComponentArray.get(index).AttributeArray.get(0).Value
                            .contains(",eq,")) {

                        temp = ComponentArray.get(index).AttributeArray.get(0).Value
                        .split(",eq,");
                        evaldet.operator = new String("==");
                    }

                    //evaldet.componentname = ComponentArray.get(index).ComponentName;

                    evaldet.evalname = ComponentArray.get(index).AttributeArray
                    .get(0).AttributeName;
                    evaldet.operands = temp;
                    System.out.println("\n\n\n\n\n" + temp[0]);
                    System.out.println("\n\n\n\n\n" + temp[1]);
                    evaldet.DataType= ComponentArray.get(index).AttributeArray
                    .get(0).DataType;

                    EvalArray.add(evaldet);

                    if (!ComponentArray.get(index).AttributeArray.get(0).Value
                            .contains("c,")) {
                        p.println("\t\t\t new String[]{\""
                                + ComponentArray.get(index).AttributeArray
                                .get(0).AttributeName
                                + "\"},");

                        p.println("\t\t\t\t new Object[]{");
                        p.println("\t\t\t\t\t new "
                                + ComponentArray.get(index).AttributeArray
                                .get(0).AttributeName + "Evaluator ()});");
                        //p.println("\t\t\t\t\t new Utility()});");

                    }

                    else if (ComponentArray.get(index).AttributeArray.get(0).Value
                            .contains("c,")) {
                        p.println("\t\t\t new String[]{\""
                                + ComponentArray.get(index).AttributeArray
                                .get(0).AttributeName + "\"},");
                        p.println("\t\t\t\t new Object[]{");
                        if (ComponentArray.get(index).AttributeArray.get(0).DataType
                                .equals("String"))
                            p.println("\t\t\t\t\t new ConstProperty(new "
                                    + ComponentArray.get(index).AttributeArray
                                    .get(0).DataType + "(\"" + temp[1]
                                                                                                    + "\"))});");
                        else
                            p.println("\t\t\t\t\t new ConstProperty(new "
                                    + ComponentArray.get(index).AttributeArray
                                    .get(0).DataType + "(" + temp[1]
                                                                                                + "))});");
                    }

                } else {
                    p.println("\t };");
                    p.println("\t ATOMIC_PLANS[" + i + "] = new AtomicPlan("
                            + ComponentArray.get(i).ComponentName+ "_Name, "
                            + ComponentArray.get(i).ComponentName+ "_Type, "
                            + ComponentArray.get(i).ComponentName
                            + ".class.getName(), contextDep_" + counter + ");");
                    p.println("\n\t {");
                    p.println("\t\t Map propertyMap = myCreateMap(");
                    p.println("\t\t\t new String[]{},");
                    p.println("\t\t\t\t\t new Object[]{});");
                }

                p.println("\n\t\t Map resourceMap = myCreateMap(");
                p.println("\t\t\t new String[]{},");
                p.println("\t\t\t\t\t new Object[]{});");

                p.println("\n\t\t Feature[] features = {");
                p.println("\n\t\t };");

                p.println("\n\t\t ATOMIC_PLANS["
                        + counter
                        + "].addPlanVariant(propertyMap, null, resourceMap, features);");
                p.println("\t }");

                counter++;
            }

        }

        p.println("\n\t return ATOMIC_PLANS;");
        p.println("}//getAtomicPlans()");

        p.println("\n private ServicePlan[] getServicePlans(){");
        p.println("\t ServicePlan[] SERVICE_PLANS= new ServicePlan[0];");
        p.println("\n\t return SERVICE_PLANS;");
        p.println("\n}//getServicePlans()");

        p.println("\n\n private CompositionPlan[] getCompositionPlans(){");
        p.println("\t Vector compositionPlans = new Vector();");

        p.println("\t HashMap roleMap = new HashMap();");
        p.println("\t roleMap.put(\"" + CompositionName
                + "App_Role\", new Role(\"" + CompositionName+ " App_Role\", "
                + CompositionName + "App));");
        for (int i = 0; i < ComponentArray.size(); i++) {
            if (ComponentArray.get(i).ComponentType.equals("ConditionalStep")
                    || ComponentArray.get(i).ComponentType.equals("Step")
                    || ComponentArray.get(i).ComponentType.equals("Query")) {
                p.println("\t roleMap.put(\""
                        + ComponentArray.get(i).ComponentName
                        + "_Type_Role\", new Role(\""
                        + ComponentArray.get(i).ComponentName
                        + "_Type_Role\", "
                        + ComponentArray.get(i).ComponentName+ "_Type));");
            }
        }

        p.println("\n\t //Create ROLES for the Component Framework");
        p.println("\t Role[] ROLES= new Role[]{");
        p.println("\t\t (Role)roleMap.get(\"" + CompositionName
                + "App_Role\"),");
        for (int i = 0; i < ComponentArray.size(); i++) {
            if (ComponentArray.get(i).ComponentType.equals("ConditionalStep")
                    || ComponentArray.get(i).ComponentType.equals("Step")
                    || ComponentArray.get(i).ComponentType.equals("Query")) {
                p.println("\t\t (Role)roleMap.get(\""
                        + ComponentArray.get(i).ComponentName
                        + "_Type_Role\"),");
            }
        }

        p.println("\t };");
        p.println("\t ComponentFrameworkModel fwModel = new ComponentFrameworkModel(ROLES);");

        p.println("\n\t //Create composition plan(s) for Composite"
                + CompositionName + " composite realization");

        p.println("\n\t String[] contextDep_Composite" + CompositionName
                + " = {");

        int index = 0;
        for (int k = 0; k < ComponentArray.size(); k++) {
            if (ComponentArray.get(k).ComponentType.equals("Task"))
                index = k;
        }

        String[] taskdep = ComponentArray.get(index).RefersTo.split(",");

        if (ComponentArray.get(index).RefersTo != null) {
            for (int i = 0; i < taskdep.length; i++) {
                String comma= new String(",");

                if (i != taskdep.length- 1)
                    p.println("\t\t new String (\"http://www.ist-music.eu/Ontology_v0_1.xml#Thing.Concept.Entity."
                            + taskdep[i]
                                                + ";http://www.ist-music.eu/Ontology_v0_1.xml#Thing.Concept.Scope."
                                                + taskdep[i] + "\")" + comma);
                else
                    p.println("\t\t new String (\"http://www.ist-music.eu/Ontology_v0_1.xml#Thing.Concept.Entity."
                            + taskdep[i]
                                                + ";http://www.ist-music.eu/Ontology_v0_1.xml#Thing.Concept.Scope."
                                                + taskdep[i] + "\")");

            }
        }
        p.println("\t };");

        p.println("\n\t //TODO:Constraints of composition are not used");
        p.println("\n\t //Feature specification");

        p.println("\n\t Vector featureSpec_Composite" + CompositionName
                + " = new Vector();");

        p.println("\n\t FeatureTypeAssociation[] featureTypeAssocs_Composite"
                + CompositionName
                + " = new FeatureTypeAssociation[featureSpec_Composite"
                + CompositionName + ".size()];");
        p.println("\t featureTypeAssocs_Composite" + CompositionName
                + " = (FeatureTypeAssociation[])featureSpec_Composite"
                + CompositionName
                + ".toArray(new FeatureTypeAssociation[featureSpec_Composite"
                + CompositionName + ".size()]);");

        p.println("\n\t //Composition_0 of realization CompositeHelloWorld");
        p.println("\n\t {");
        p.println("\t\t //Connection spec");
        p.println("\t\t ConnectionSpec[] connections = new ConnectionSpec[]{");
        p.println("\t\t };");
        p.println("\t\t //Port delegation specification");
        p.println("\t\t PortDelegationSpec[] delegations = new PortDelegationSpec[]{");
        p.println("\t\t };");

        p.println("\n\t\t //Plans for node deployment spec_0");
        p.println("\n\t\t {");
        p.println("\n\t\t\t NodeDeploymentSpec[] deployments = new NodeDeploymentSpec[]{");
        p.println("\n\t\t\t };");
        p.println("\n\t\t\t CompositionSpec composition = new CompositionSpec(fwModel, deployments, connections, delegations, featureTypeAssocs_Composite"
                + CompositionName + ");");
        p.println("\n\t\t\t CompositionPlan compPlan = new CompositionPlan(Composite"
                + CompositionName
                + "_Name, "
                + CompositionName
                + "App, Composite"
                + CompositionName
                + ".class.getName(), contextDep_Composite"
                + CompositionName
                + ", composition);");
        p.println("\n\t\t\t compositionPlans.add(compPlan);");

        p.println("\n\t\t\t {");
        p.println("\n\t\t\t\t Map propertyMap = myCreateMap(");

        int k;
        int ind = 0;
        for (k = 0; k < ComponentArray.size(); k++) {
            if (ComponentArray.get(k).ComponentType.equals("Task"))
                ind = k;
        }

        String[] taskprop = null;

        if(ComponentArray.get(ind).RefersTo!=null)
            taskprop = ComponentArray.get(ind).RefersTo.split(",");

        // Global Context Dependencies (trigger and condition)

        String compcomma= new String(",");

        int com = 0;

        p.print("\n\t\t\t\t new String[]{");

        for (int a = 0; a < taskprop.length; a++) {
            for (int j = 0; j < ComponentArray.size(); j++) {
                if (ComponentArray.get(j).ComponentName.equals(taskprop[a])) {
                    // p.println("\t\t\t new String[]{\""+
                    // ComponentArray.get(j).AttributeArray.get(0).AttributeName
                    // + "\"},");
                    com = j;



                    if (!ComponentArray.get(com).AttributeArray.get(0).Value
                            .contains("c,")) {
                        //EvalArray.add(compevaldet);

                        //p.println("\t\t\t\t new String[]{");



                        if(a!=taskprop.length-1)
                            p.print("\""
                                    + ComponentArray.get(com).AttributeArray
                                    .get(0).AttributeName+"\",");
                        else {
                            p.print("\""
                                    + ComponentArray.get(com).AttributeArray
                                    .get(0).AttributeName+"\",IPropertyEvaluator.UTILITY_PROPERTY},");

                        }
                        //
                        //+ "\",IPropertyEvaluator.UTILITY_PROPERTY},");


                    }else if(ComponentArray.get(com).AttributeArray
                            .get(0).Value.contains("c,")) {

                        //p.println("\t\t\t\t new String[]{");

                        if(a!=taskprop.length-1)
                            p.print("\""
                                    + ComponentArray.get(com).AttributeArray
                                    .get(0).AttributeName+"\",");


                        else {
                            p.print("\""
                                    + ComponentArray.get(com).AttributeArray
                                        .get(0).AttributeName+"\",IPropertyEvaluator.UTILITY_PROPERTY},");
                        }
                    }

                    else {
                        p.print("},");

                    }

                }
            }
        }

        p.println("\n\t\t\t\t new Object[]{");

        EvaluatorDetail compevaldet = new EvaluatorDetail();

        int com1 = 0;
        for (int z = 0; z < taskprop.length; z++) {
            for (int y = 0; y < ComponentArray.size(); y++) {
                if (ComponentArray.get(y).ComponentName.equals(taskprop[z])) {

                    com1 = y;


                    int compflag = 0;
                    String comptemp[] = null;


                    if (ComponentArray.get(com1).AttributeArray.get(0).Value
                            .contains(",p,")) {

                        comptemp = ComponentArray.get(com1).AttributeArray
                        .get(0).Value.split(",p,");
                        compevaldet.operator = new String("+");
                    } else if (ComponentArray.get(com1).AttributeArray
                            .get(0).Value.contains(",s,")) {

                        comptemp = ComponentArray.get(com1).AttributeArray
                        .get(0).Value.split(",s,");
                        compevaldet.operator = new String("-");
                    } else if (ComponentArray.get(com1).AttributeArray
                            .get(0).Value.contains(",d,")) {

                        comptemp = ComponentArray.get(com1).AttributeArray
                        .get(0).Value.split(",d,");
                        compevaldet.operator = new String("/");
                    } else if (ComponentArray.get(com1).AttributeArray
                            .get(0).Value.contains(",m,")) {

                        comptemp = ComponentArray.get(com1).AttributeArray
                        .get(0).Value.split(",m,");
                        compevaldet.operator = new String("*");
                    } else if (ComponentArray.get(com1).AttributeArray
                            .get(0).Value.contains(",g,")) {

                        comptemp = ComponentArray.get(com1).AttributeArray
                        .get(0).Value.split(",g,");
                        compevaldet.operator = new String(">");
                    } else if (ComponentArray.get(com1).AttributeArray
                            .get(0).Value.contains(",ge,")) {

                        comptemp = ComponentArray.get(com1).AttributeArray
                        .get(0).Value.split(",ge,");
                        compevaldet.operator = new String(">=");
                    } else if (ComponentArray.get(com1).AttributeArray
                            .get(0).Value.contains(",l,")) {

                        comptemp = ComponentArray.get(com1).AttributeArray
                        .get(0).Value.split(",l,");
                        compevaldet.operator = new String("<");
                    } else if (ComponentArray.get(com1).AttributeArray
                            .get(0).Value.contains(",le,")) {

                        comptemp = ComponentArray.get(com1).AttributeArray
                        .get(0).Value.split(",le,");
                        compevaldet.operator = new String("<=");
                    }

                    else if (ComponentArray.get(com1).AttributeArray
                            .get(0).Value.contains(",eq,")) {

                        comptemp = ComponentArray.get(com1).AttributeArray
                        .get(0).Value.split(",eq,");
                        compevaldet.operator = new String("==");

                        System.out.println(ComponentArray.get(com1).AttributeArray
                        .get(0).AttributeName+" "+ComponentArray.get(com1).AttributeArray
                        .get(0).Value);

                        System.out.println(compevaldet.operator);
                    }

                    //compevaldet.componentname = ComponentArray.get(com1).ComponentName;
                    compevaldet.evalname = ComponentArray.get(com1).AttributeArray
                    .get(0).AttributeName;
                    compevaldet.operands = comptemp;
                    System.out.println("\n\n\n\n\n" + comptemp[0]);
                    System.out.println("\n\n\n\n\n" + comptemp[1]);
                    compevaldet.DataType = ComponentArray.get(com1).AttributeArray
                    .get(0).DataType;



                    EvalArray.add(compevaldet);

                    if (!ComponentArray.get(com1).AttributeArray.get(0).Value
                            .contains("c,")) {

                        if(z!=taskprop.length-1)
                            p.println("\t\t\t\t\t\t new "
                                    + ComponentArray.get(com1).AttributeArray.get(0).AttributeName + "Evaluator (),");

                        else {
                            p.println("\t\t\t\t\t\t new "
                                    + ComponentArray.get(com1).AttributeArray.get(0).AttributeName + "Evaluator (),");

                            p.println("\t\t\t\t\t\t new Utility()});");


                        }

                        //
                        //p.println("\t\t\t\t\t\t new Utility()});");
                    }

                    else if(ComponentArray.get(com1).AttributeArray
                            .get(0).Value.contains("c,")) {

                        if(z!=taskprop.length-1){

                            if (ComponentArray.get(com1).AttributeArray.get(0).DataType.equals("String"))
                                p.println("\t\t\t\t\t\t new ConstProperty(new "+ ComponentArray.get(com1).AttributeArray.get(0).DataType+ "(\""+ comptemp[1] + "\")),");
                            else
                                p.println("\t\t\t\t\t\t new ConstProperty(new "+ ComponentArray.get(com1).AttributeArray.get(0).DataType+ "("+ comptemp[1] + ")),");
                        }

                        else{

                            if (ComponentArray.get(com1).AttributeArray.get(0).DataType.equals("String"))
                                p.println("\t\t\t\t\t\t new ConstProperty(new "+ ComponentArray.get(com1).AttributeArray.get(0).DataType+ "(\""+ comptemp[1] + "\")),");
                            else
                                p.println("\t\t\t\t\t\t new ConstProperty(new "+ ComponentArray.get(com1).AttributeArray.get(0).DataType+ "("+ comptemp[1] + ")),");

                            p.println("\t\t\t\t\t\t new Utility()});");

                        }



                    }

                    else {
                        p.println("});");
                    }



                }
            }

        }













//
// p.println("\t\t\t\t\t new Object[]{");
// p.println("\t\t\t\t\t\t new "
// + ComponentArray.get(com).AttributeArray
// .get(0).AttributeName + "Evaluator (),");
// p.println("\t\t\t\t\t\t new Utility()});");
//
// }
//
// else if (ComponentArray.get(compcondind).AttributeArray
// .get(0).Value.contains("c,")) {
// p.println("\t\t\t\t new String[]{\""
// + ComponentArray.get(compcondind).AttributeArray
// .get(0).AttributeName + "\"},");
//
// p.println("\t\t\t\t\t new Object[]{");
// if (ComponentArray.get(compcondind).AttributeArray
// .get(0).DataType.equals("String"))
// p.println("\t\t\t\t\t\t new ConstProperty(new "
// + ComponentArray.get(compcondind).AttributeArray
// .get(0).DataType+ "(\""
// + comptemp[1] + "\"))});");
// else
// p.println("\t\t\t\t\t\t new ConstProperty(new "
// + ComponentArray.get(compcondind).AttributeArray
// .get(0).DataType+ "("
// + comptemp[1] + "))});");
// }
//
// else {
// p.println("\n\t\t\t\t new String[]{},");
// p.println("\n\t\t\t\t\t new Object[]{});");
// }
//
//}
//}
//}

/*
  * if (ComponentArray.get(index).RefersTo != null) {
  * p.print("\n\t\t\t\t\t new String[]{\""); for (int l = 0; l <
  * taskprop.length; l++) { for (int j = 0; j < ComponentArray.size();
  * j++) {
  *
  * if (ComponentArray.get(j).ComponentName .equals(taskprop[l])) {
  *
  * if (l!=taskprop.length -1)
  * p.print(ComponentArray.get(j).AttributeArray
  * .get(0).AttributeName+compcomma);
  *
  * else if(l==taskprop.length -1)
  * p.print(ComponentArray.get(j).AttributeArray
  * .get(0).AttributeName+"\",IPropertyEvaluator.UTILITY_PROPERTY },");
  *
  *
  * index = j; }
  *
  * }
  *
  * }
  *
  * p.println("\n\t\t\t\t\t\t new Object[]{"); // System.out.println(j);
  * p.println("\t\t\t\t\t new ConstProperty(new " +
  * ComponentArray.get(index).AttributeArray.get(0).DataType+ "(" +
  * ComponentArray.get(index).AttributeArray.get(0).Value + "))});");
  *
  * } else {
  *
  * p.println("\n\t\t\t\t\t new String[]{},");
  * p.println("\n\t\t\t\t\t\t new Object[]{});"); }
  */
// end of global context dependencies

p.println("\n\t\t\t\t Map resourceMap = myCreateMap(");
p.println("\n\t\t\t\t\t new String[]{},");
p.println("\n\t\t\t\t\t\t new Object[]{});");
p.println("\n\t\t\t\t compPlan.addPlanVariant(propertyMap, null, resourceMap, null);");
p.println("\t\t\t }");
p.println("\t\t }");
p.println("\t }");
p.println("\t return (CompositionPlan[]) compositionPlans.toArray(new CompositionPlan[compositionPlans.size()]);");
p.println("}//getCompositionPlans()");

p.println("\n public IPlan[] getPlans(){");
p.println("\t IPlan[] atomicPlans = getAtomicPlans();");
p.println("\t IPlan[] compositionPlans = getCompositionPlans();");
p.println("\t IPlan[] servicePlans = getServicePlans();");
p.println("\n\t IPlan[] plans = new IPlan[atomicPlans.length + compositionPlans.length + servicePlans.length];");
p.println("\t System.arraycopy(atomicPlans, 0, plans, 0, atomicPlans.length);");
p.println("\t System.arraycopy(compositionPlans, 0, plans, atomicPlans.length, compositionPlans.length);");
p.println("\t System.arraycopy(servicePlans, 0, plans, atomicPlans.length+compositionPlans.length, servicePlans.length);");
p.println("\t return plans;");
p.println("}");

p.println("\n public IPlan[] getExtensionPlans(){");
p.println("\t return new IPlan[0];");
p.println("}");

// start of utility function

p.println("\n class Utility extends AbstractPropertyEvaluator{");

long number2 = (long) Math.floor(Math.random() * 9000000000000L) + 1000000000000L;
p.println("\t private static final long serialVersionUID = " + number2
        + "L;");

p.println("\n\t public Object evaluate(IContextValueAccess context, IPropertyEvaluatorContext evalContext)");
p.println("\t {");
p.println("\n\t\t double utility = 0.0;");
p.println("\n\t\t double temputility = 0.0;");
p.println("\n\t\t int count = 0;");
p.println("\n\t\t //contextReferences");

for (int i = 0; i < ComponentArray.size(); i++) {
    if (ComponentArray.get(i).ComponentType.equals("Task")) {



        String datatype = null;
        int search = 0;

        String[] tasdep = ComponentArray.get(index).RefersTo.split(",");


        for(int t =0;t<tasdep.length;t++){

            for (int a = 0; a < ComponentArray.size(); a++) {
                if (ComponentArray.get(a).ComponentName
                        .equals(tasdep[t])){
                    search = a;
                    break;
                }
            }

            if (ComponentArray.get(search).AttributeArray.get(0).DataType
                    .equals("Boolean"))
                datatype = "Bool";
            else
                datatype = ComponentArray.get(search).AttributeArray.get(0).DataType;

            String defaultval = null;
            if (datatype.equals("Bool"))
                defaultval = new String("false");
            else if(datatype.equals("Int"))
                defaultval = new String("0");
            else if(datatype.equals("Double"))
                defaultval = new String("0.0");





            p.println("\n\t\t "
                    + ComponentArray.get(search).AttributeArray.get(0).DataType
                    .toLowerCase()
                    + " "
                    + ComponentArray.get(search).AttributeArray.get(0).AttributeName
                    + "= context.get"
                    + datatype
                    + "Value(\"http://www.ist-music.eu/Ontology_v0_1.xml#Thing.Concept.Entity."
                    + ComponentArray.get(i).RefersTo
                    + ";http://www.ist-music.eu/Ontology_v0_1.xml#Thing.Concept.Scope."
                    + ComponentArray.get(i).RefersTo + "\", "+defaultval+");");
            p.println("\n\t\t //rolePropertyReferences");
            p.println("\n\t\t "
                    + ComponentArray.get(search).AttributeArray.get(0).DataType
                    .toLowerCase()
                    + " "
                    + ComponentArray.get(search).AttributeArray.get(0).AttributeName
                    + "Provided = (("
                    + ComponentArray.get(search).AttributeArray.get(0).DataType
                    + ") evalContext.evaluate(\""
                    + ComponentArray.get(search).AttributeArray.get(0).AttributeName
                    + "Provided\", context))."
                    + ComponentArray.get(search).AttributeArray.get(0).DataType
                    .toLowerCase() + "Value();");
            p.println("\n\t\t //ownPropertyReferences");

            int opind = 0;

            String abc = null;

            for (int q = 0; q < EvalArray.size(); q++) {
                abc = EvalArray.get(q).evalname;
                if (abc.equals(ComponentArray
                        .get(search).AttributeArray.get(0).AttributeName)){
                    opind = q;
                    break;
                }
            }

            System.out.println(ComponentArray
                        .get(search).AttributeArray.get(0).AttributeName+"1");

            System.out.println(EvalArray.get(opind).evalname+"2");
            System.out.println("\n\n\n\n"+EvalArray.get(opind).operator+"3");

            System.out.println("\n\n\n\n");

            p.println("\n\t\t if ("
                    + ComponentArray.get(search).AttributeArray.get(0).AttributeName
                    + " "
                    + EvalArray.get(opind).operator
                    + " "
                    + ComponentArray.get(search).AttributeArray.get(0).AttributeName
                    + "Provided) utility = 1.0;");
            p.println("\n\t\t else utility = 0.0;");
        }
    }

}

// other context dependencies

for (int i = 0; i < ComponentArray.size(); i++) {
    if (ComponentArray.get(i).ComponentType.equals("ConditionalStep")) {

        if (ComponentArray.get(i).RefersTo != null) {
            String datatype = null;
            int search = 0;
            for (int a = 0; a < ComponentArray.size(); a++) {
                if (ComponentArray.get(a).ComponentName
                        .equals(ComponentArray.get(i).RefersTo)){
                    search = a;
                    break;
                }
            }

            if (ComponentArray.get(search).AttributeArray.get(0).DataType
                    .equals("Boolean"))
                datatype = "Bool";
            else
                datatype = ComponentArray.get(search).AttributeArray
                .get(0).DataType;

            String def = null;
            if (datatype.equals("Bool"))
                def = new String("false");
            else if(datatype.equals("Int"))
                def = new String("0");
            else if(datatype.equals("Double"))
                def = new String("0.0");










            p.println("\n\t\t "
                    + ComponentArray.get(search).AttributeArray.get(0).DataType
                    .toLowerCase()
                    + " "
                    + ComponentArray.get(search).AttributeArray.get(0).AttributeName
                    + "= context.get"
                    + datatype
                    + "Value(\"http://www.ist-music.eu/Ontology_v0_1.xml#Thing.Concept.Entity."
                    + ComponentArray.get(i).RefersTo
                    + ";http://www.ist-music.eu/Ontology_v0_1.xml#Thing.Concept.Scope."
                    + ComponentArray.get(i).RefersTo + "\", "+def+");");

            p.println("\n\t\t //rolePropertyReferences");

            p.println("\n\t\t "
                    + ComponentArray.get(search).AttributeArray.get(0).DataType
                    .toLowerCase()
                    + " "
                    + ComponentArray.get(search).AttributeArray.get(0).AttributeName
                    + "Provided = (("
                    + ComponentArray.get(search).AttributeArray.get(0).DataType
                    + ") evalContext.evaluate(\""
                    + ComponentArray.get(search).AttributeArray.get(0).AttributeName
                    + "Provided\", context))."
                    + ComponentArray.get(search).AttributeArray.get(0).DataType
                    .toLowerCase() + "Value();");
            p.println("\n\t\t //ownPropertyReferences");

            int opind = 0;

            for (int q = 0; q < EvalArray.size(); q++) {
                if (EvalArray.get(q).evalname.equals(ComponentArray
                        .get(search).ComponentName))
                    opind = q;
            }

            p.println("\n\t\t if ("
                    + ComponentArray.get(search).AttributeArray.get(0).AttributeName
                    + " "
                    + EvalArray.get(opind).operator
                    + " "
                    + ComponentArray.get(search).AttributeArray.get(0).AttributeName
                    + "Provided) temputility = 1.0;");
            p.println("\n\t\t else temputility = 0.0;");
            p.println("\n\t\t utility = utility + temputility;");
            p.println("\n\t\t count++;");

        }
    }
}

p.println("\n\t\t utility = utility/count;");

p.println("\n\t\t return new Double(utility);");

p.println("\n\t }");
p.println("\n }");

// end of utility function

// Property Evaluator Class

for (int m= 0; m< EvalArray.size(); m++) {
    if (!EvalArray.get(m).operands[0].equals("c")) {
        p.println("\n class " + EvalArray.get(m).evalname
                + "Evaluator extends AbstractPropertyEvaluator{");
        long newnumber = (long) Math
        .floor(Math.random() * 9000000000000L) + 1000000000000L;
        p.println("\t private static final long serialVersionUID = "
                + newnumber + "L;");

        p.println("\n\t public Object evaluate(IContextValueAccess context, IPropertyEvaluatorContext evalContext){");

        String[] newtemp = new String[2];

        newtemp[0] = EvalArray.get(m).operands[0].substring(0,
                EvalArray.get(m).operands[0].indexOf("."));
        newtemp[1] = EvalArray.get(m).operands[0].substring(
                EvalArray.get(m).operands[0].indexOf(".") + 1,
                EvalArray.get(m).operands[0].length());
        System.out.println(newtemp[0]);
        p.println("\n\t\t " + EvalArray.get(m).DataType+ " "
                + newtemp[0] + "_Type_" + EvalArray.get(m).evalname
                + " = ((" + EvalArray.get(m).DataType
                + ") evalContext.evaluateForRole(\"" + newtemp[1]
                + "\", context, \"" + newtemp[0] + "_Type_Role\"))."
                + EvalArray.get(m).DataType.toLowerCase() + "Value ();");
        p.println("\n\t\t " + EvalArray.get(m).DataType+ " "
                + EvalArray.get(m).evalname + " = " + newtemp[0]
                + "_Type_" + EvalArray.get(m).evalname + " "
                + EvalArray.get(m).operator + " "
                + EvalArray.get(m).operands[1] + ";");
        p.println("\n\t\t return new " + EvalArray.get(m).DataType
                + "(" + EvalArray.get(m).evalname + ");");
        p.println("\n\t }");
        p.println("\n }");

    }
}

p.println("\n private HashMap myCreateMap(String[] keys, Object[] values){");
p.println("\t HashMap propMap = new HashMap();");
p.println("\t for(int i = 0; i < keys.length; i++){");
p.println("\t\t propMap.put(keys[i], values[i]);");
p.println("\t }");
p.println("\t return propMap;");
p.println(" }");
p.println("}");

// end of main file
p.close();

// generate other files

for (int i = 0; i < ComponentArray.size(); i++) {
    if (ComponentArray.get(i).ComponentType.equals("ConditionalStep")
            || ComponentArray.get(i).ComponentType.equals("Step")
            || ComponentArray.get(i).ComponentType.equals("Query")) {

        FileOutputStream output = new FileOutputStream(
                ComponentArray.get(i).ComponentName+ ".java");

        PrintStream pout = new PrintStream(output);

        pout.println("/*");
        pout.println("* @author KM Imtiaz-Ud-Din");

        DateFormat newdateFormat = new SimpleDateFormat("dd-MMM-yyyy ");
        Date newdate = new Date();
        pout.println("* Created on " + newdateFormat.format(newdate));
        pout.println("*");
        pout.println("*/");

        if (CompositionName != null)
            pout.println("\n\npackage org.istmusic.UbiCompServiceComp."
                    + CompositionName.toLowerCase() + ";");







        pout.println("\nimport org.istmusic.mw.adaptation.configuration.ConfigurableImpl;");
        pout.println("\nimport org.UbiMusic.Services."+ ComponentArray.get(i).ComponentName+"Service;");
        pout.println("\npublic class "
                + ComponentArray.get(i).ComponentName
                + " extends ConfigurableImpl {");
        pout.println("\t public void startActivity() {");
        pout.println("\t\t " + ComponentArray.get(i).ComponentName+" Service "
                + "service = new "
                + ComponentArray.get(i).ComponentName+ "Service();");
        for (int s = 0; s < ComponentArray.get(i).AttributeArray.size(); s++)
            pout.println("\t\t service.set"
                    + ComponentArray.get(i).AttributeArray.get(s).AttributeName
                    + "(\""
                    + ComponentArray.get(i).AttributeArray.get(s).Value
                    + "\");");

        pout.println("\t\t service.start();");
        pout.println("\t }");
        pout.println("}");

    }
}

// generate the composite file

FileOutputStream compoutput = new FileOutputStream("Composite"
        + CompositionName+ ".java");

PrintStream cpout = new PrintStream(compoutput);

cpout.println();
cpout.println("/*");

cpout.println("* @author KM Imtiaz-Ud-Din");

DateFormat ndateFormat = new SimpleDateFormat("dd-MMM-yyyy");
Date ndate = new Date();
cpout.println("* Created on " + ndateFormat.format(ndate));
cpout.println("*");
cpout.println("*/");

if (CompositionName != null)
    cpout.println("\n\npackage org.istmusic.UbiCompServiceComp."
            + CompositionName.toLowerCase() + ";");

cpout.println("\nimport org.istmusic.mw.adaptation.configuration.ConfigurableImpl;");
cpout.println("\npublic class " + "Composite" + CompositionName
        + " extends ConfigurableImpl {");
cpout.println("\n\t public " + "Composite" + CompositionName+ "(){");
cpout.println("\n\t\t super();");
cpout.println("\n\t\t System.out.println(\"Composition created...\");");
cpout.println("\n\t }");
cpout.println("\n }");

}

}
