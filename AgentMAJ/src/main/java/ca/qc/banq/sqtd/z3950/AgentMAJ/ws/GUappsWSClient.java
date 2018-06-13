package ca.qc.banq.sqtd.z3950.AgentMAJ.ws;

import ca.qc.banq.sqtd.z3950.AgentMAJ.MAJService;
import ca.qc.banq.sqtd.z3950.AgentMAJ.config.AppConfig;
import ca.qc.banq.sqtd.z3950.model.Recherche;
import ca.qc.banq.sqtd.z3950.model.Resultat;
import ca.qc.banq.sqtd.z3950.model.Terme;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.ws.WebServiceException;
import java.io.ByteArrayOutputStream;
import java.util.List;

@Component
public class GUappsWSClient {

    @Autowired
    private AppConfig appConfig;

    private static final Logger logger = LoggerFactory.getLogger(GUappsWSClient.class);

    public void udpateDemandesTraitement(List<Recherche> recherches)
            throws ParserConfigurationException, TransformerException,
            HttpServerErrorException {
        Document xmlDocument = marshallRechercheToXML(recherches);

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_XML);

        byte[] requestBody = documentToBytes(xmlDocument);
        logger.info("Posting XML: {}", new String(requestBody));

        final String servicePath = "/GUapps/seam/resource/restv1/Z3950/udpateDemandesTraitement";
        String serviceUrl = String.format("%s%s", appConfig.getSqtdServer(), servicePath);

        ResponseEntity<String> response = restTemplate.exchange(serviceUrl,
                                                                HttpMethod.POST,
                                                                new HttpEntity(requestBody, headers),
                                                                String.class);


        int statusCode = response.getStatusCodeValue();
        boolean success = (statusCode >= 200 && statusCode <= 299);

        if (!success) {
            throw new WebServiceException("Server returned HTTP status code " + statusCode);
        }
    }


    private Document marshallRechercheToXML(List<Recherche> recherches) throws ParserConfigurationException {
        DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder docBuilder = docFactory.newDocumentBuilder();

        // root elements
        Document doc = docBuilder.newDocument();
        Element rootElement = doc.createElementNS("http://sqtd.banq.qc.ca/ws/z3950/recherche", "z3950RecherchesDefinition");
        doc.appendChild(rootElement);

        for (Recherche recherche: recherches) {
            Element rechercheElement = doc.createElement("recherche");
            rootElement.appendChild(rechercheElement);

            Element rechercheId = doc.createElement("recherche_id");
            rechercheId.appendChild(doc.createTextNode(recherche.getRechercheID().toString()));
            rechercheElement.appendChild(rechercheId);

            Element username = doc.createElement("username");
            username.appendChild(doc.createTextNode(recherche.getUsagerID().toString()));
            rechercheElement.appendChild(username);

            // ajout des termes
            for (Terme terme : recherche.getTermes()) {
                Element termeElement = doc.createElement("terme");
                termeElement.setAttribute("noNormalise", terme.getNumeroNormalise());
                termeElement.setAttribute("typeNoNormalise", terme.getTypeNumeroNormalise());
                if (terme.isOuvrageQuebecois() != null) {
                    termeElement.setAttribute("ouvrageQuebecois", terme.isOuvrageQuebecois() ? "1" : "0");
                }
                if (terme.isOuvrageFrancophone() != null) {
                    termeElement.setAttribute("ouvrageFrancophone", terme.isOuvrageFrancophone() ? "1" : "0");
                }
                rechercheElement.appendChild(termeElement);

                // ajout des notices
                for (Resultat resultat : terme.getResultats()) {
                    Element resultatElement = doc.createElement("notice");

                    Element biblioID = doc.createElement("biblioID");
                    biblioID.appendChild(doc.createTextNode(String.valueOf(resultat.getBiblioID())));
                    resultatElement.appendChild(biblioID);

                    Element niveauTraitement = doc.createElement("niveauTraitement");
                    niveauTraitement.appendChild(doc.createTextNode(String.valueOf(resultat.getNiveauTraitement())));
                    resultatElement.appendChild(niveauTraitement);

                    Element noticePrincipale = doc.createElement("noticePrincipale");
                    noticePrincipale.appendChild(doc.createTextNode(String.valueOf(resultat.isNoticePrincipale())));
                    resultatElement.appendChild(noticePrincipale);
                    termeElement.appendChild(resultatElement);
                }
            }
        }

        return doc;
    }

    public static byte[] documentToBytes(Document document) throws TransformerException {
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();
        DOMSource source = new DOMSource(document);
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        StreamResult result = new StreamResult(stream);
        transformer.transform(source, result);
        return stream.toByteArray();
    }
}
