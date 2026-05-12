import java.io.File;
import java.util.Scanner;


import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.w3c.dom.Document;

public class Operacoes {

    Scanner sc = new Scanner(System.in);
   
    public void menu(){
        System.out.println("===Menu===");
        System.out.println("[1] Cadastrar aluno");
        System.out.println("[2] Exibir Relatorio");
        System.out.println("[0] Sair");
    }
    public void cadastrarAluno()throws Exception{ 


        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();

        File arquivo = new File("alunos.xml");
        if (arquivo.exists()) {
            System.out.println("Arquivo ja existente");
            Document doc = builder.parse(arquivo);

            doc.getDocumentElement().normalize();
            Element raiz = doc.createElement("alunos");
            Element aluno = doc.createElement("aluno");
            Element nome = doc.createElement("nome");
            Element nota = doc.createElement("nota");


            String nomeAl = sc.nextLine();
            nome.setTextContent(nomeAl);

            String notaAl = sc.nextLine();
            nota.setTextContent(notaAl);
            
            doc.appendChild(raiz);
            raiz.appendChild(aluno);
            aluno.appendChild(nome);
            aluno.appendChild(nota);

            TransformerFactory tf = TransformerFactory.newInstance();

            Transformer transformer = tf.newTransformer();

            DOMSource source = new DOMSource(doc);

            StreamResult result = new StreamResult(new File("alunos.xml"));

            transformer.transform(source, result);
        }else{

            Document doc = builder.newDocument();
            Element raiz = doc.createElement("alunos");
            Element aluno = doc.createElement("aluno");
            Element nome = doc.createElement("nome");
            Element nota = doc.createElement("nota");


            String nomeAl = sc.nextLine();
            nome.setTextContent(nomeAl);

            String notaAl = sc.nextLine();
            nota.setTextContent(notaAl);

            doc.appendChild(raiz);
            raiz.appendChild(aluno);
            aluno.appendChild(nome);
            aluno.appendChild(nota);

            TransformerFactory tf = TransformerFactory.newInstance();

            Transformer transformer = tf.newTransformer();

            DOMSource source = new DOMSource(doc);

            StreamResult result = new StreamResult(new File("alunos.xml"));

            transformer.transform(source, result);
        }

        
        sc.close();
        
    }

    public void exibirRelatorio() throws Exception{
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new File("alunos.xml"));

        
        doc.getDocumentElement().normalize();

        double media = 0;
        int cont = 0;
        int contM7 = 0;
        double maior = 0;
        NodeList lista = doc.getElementsByTagName("aluno");
        for(int i = 0; i < lista.getLength(); i++){ 

            Element aluno = (Element) lista.item(i);
            String nome = aluno.getElementsByTagName("nome").item(0).getTextContent();

           
            String nota = aluno.getElementsByTagName("nota").item(0).getTextContent();

            System.out.println(nome + " - " + nota);
                        
            System.out.println("------------------------------------------");
            double notaConvert = Double.parseDouble(nota);
            
            media += notaConvert;

            if (notaConvert >= 7.0) {
                contM7++;
            }
            
            
        }
        Element alunoMaiorNota = (Element) lista.item(0);
        for(int i = 0; i < lista.getLength(); i++){ 
            
            Element aluno = (Element) lista.item(i);
           
            String nota = aluno.getElementsByTagName("nota").item(0).getTextContent();
           

            double notaConvert = Double.parseDouble(nota);
            if (notaConvert > maior) {
                maior = notaConvert;
                alunoMaiorNota = (Element) lista.item(i);
            }
        } 
        System.out.println("Media das notas: " + media/cont);
        System.out.println("Aluno com maior nota: " + alunoMaiorNota);
        System.out.println("Alunos com nota maior ou igual a 7: " + contM7);
    }
}

        
       
       
