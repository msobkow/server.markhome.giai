/*
 *	server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 2.13 Code Fractal Library Services
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Library Services are Licensed under the GiAI Ethical Library General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License, Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.) To purchase GiAI 1.1 Ethical Commercial
 *	Licenses, contact Mark Stephen Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and tool development plans, arrange payment
 *	using Canadian legal currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and possibly modify the licensed code.  The
 *	specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Library Services is an "ethical" project because all of the source code requires that users, developers, integrators, or distributors
 *	of any kind that rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada, usually
 *	through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court interpretations, it
 *	provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political and religious
 *	choices as you see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody who is in Canada that
 *	is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the GiAI Ethical licenses DO NOT recognize
 *	the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights. Human Rights are endemic to being a human being and
 *	may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-Library-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import org.apache.commons.codec.binary.Base64;
// import org.apache.xerces.xni.grammars.Grammar;
import org.xml.sax.*;

public class CFTipClientHandler
	extends CFLibXmlCoreSaxParser
{

	// The namespace URI of the supported schema
	public final static String	SCHEMA_XMLNS = "http://msscf.org:8088/msscf/2.0.13/CFTipServerInfo";

	// The source for loading the supported schema
	public final static String	SCHEMA_URI = "http://msscf.org:8088/msscf/2.0.13/xsd/cftip-2.13-serverinfo.xsd";
	public final static String	SCHEMA_ROOT_URI = "/xsd/cftip-2.13-serverinfo.xsd";

	// protected static Grammar myGrammar = null;
	
	// Constructors

	public CFTipClientHandler() {
		super();
		setRootElementHandler( getSaxRqstRootHandler() );
		// if( myGrammar == null ) {
		// 	InputStream input;
		// 	File file = new File( SCHEMA_URI );
		// 	if( file.exists() ) {
		// 		try {
		// 			input = new FileInputStream( file );
		// 		}
		// 		catch( Exception e ) {
		// 			input = null;
		// 		}
		// 		if( input != null ) {
		// 			myGrammar = addToGrammarPool( SCHEMA_URI, input );
		// 		}
		// 	}
		// 	else {
		// 		input = getClass().getResourceAsStream( SCHEMA_ROOT_URI );
		// 		if( input != null ) {
		// 			myGrammar = addToGrammarPool( SCHEMA_ROOT_URI, input );
		// 		}
		// 	}
		// }
		initParser();
	}

	public CFTipClientHandler( ICFLibMessageLog logger ) {
		super( logger );
		setRootElementHandler( getSaxRqstRootHandler() );
		// if( myGrammar == null ) {
		// 	InputStream input;
		// 	File file = new File( SCHEMA_URI );
		// 	if( file.exists() ) {
		// 		try {
		// 			input = new FileInputStream( file );
		// 		}
		// 		catch( Exception e ) {
		// 			input = null;
		// 		}
		// 		if( input != null ) {
		// 			myGrammar = addToGrammarPool( SCHEMA_URI, input );
		// 		}
		// 	}
		// 	else {
		// 		input = getClass().getResourceAsStream( SCHEMA_ROOT_URI );
		// 		if( input != null ) {
		// 			myGrammar = addToGrammarPool( SCHEMA_ROOT_URI, input );
		// 		}
		// 	}
		// }
		initParser();
	}

	// The Response Handler for the incoming response messages

	private ICFTipResponseHandler responseHandler = null;

	public ICFTipResponseHandler getResponseHandler() {
		return( responseHandler );
	}

	public void setResponseHandler( ICFTipResponseHandler value ) {
		final String S_ProcName = "setResponseHandler";
		if( value == null ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				1,
				"value" );
		}
		responseHandler = value;
	}

	// Server Information

	private CFTipServerInfo serverInfo = null;

	public CFTipServerInfo getServerInfo() {
		return( serverInfo );
	}

	void setServerInfo( CFTipServerInfo value ) {
		serverInfo = value;
	}

	// Session key and accessors
	
	private SecretKey sessionKey = null;
	
	public void initSessionKey() throws NoSuchAlgorithmException {
		KeyGenerator kg = KeyGenerator.getInstance( "AES" );
		kg.init( 256, new SecureRandom() );
		sessionKey = kg.generateKey();
	}

	public byte[] getEncodedSessionKey()
	throws NoSuchAlgorithmException,
		NoSuchPaddingException,
		InvalidKeyException,
		IllegalBlockSizeException
	{
		final String S_ProcName = "getEncodedSessionKey";
		
		if( sessionKey == null ) {
			throw new CFLibUsageException( getClass(),
				S_ProcName,
				"Session key must be initialized by initSessionKey()" );
		}
		
		byte encoded[] = sessionKey.getEncoded();
		
		return( encoded );
	}

	public void setEncodedSessionKey( byte encoded[] )
	throws NoSuchAlgorithmException,
		NoSuchPaddingException,
		InvalidKeyException,
		InvalidKeySpecException
	{
		sessionKey = new SecretKeySpec( encoded, "AES" );
	}

	public byte[] encryptWithSessionKey( IvParameterSpec ivspec, byte value[] )
	throws InvalidKeyException,
		NoSuchAlgorithmException,
		NoSuchPaddingException,
		IllegalBlockSizeException,
		BadPaddingException,
		InvalidAlgorithmParameterException
	{
		final String S_ProcName = "encryptWithClientPrivateKey";

		if( sessionKey == null ) {
			throw new CFLibUsageException( getClass(),
				S_ProcName,
				"Session key must be initialized by initSessionKey()" );
		}

		Cipher cipher = Cipher.getInstance( "AES/CBC/PKCS5Padding" );
		if( cipher == null ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				0,
				"cipher" );
		}

		cipher.init( Cipher.ENCRYPT_MODE, sessionKey, ivspec );

		byte encrypted[] = cipher.doFinal( value );

		return( encrypted );
	}

	public byte[] decryptWithSessionKey( IvParameterSpec ivspec, byte value[] )
	throws NoSuchAlgorithmException,
		NoSuchPaddingException,
		InvalidKeyException,
		IllegalBlockSizeException,
		BadPaddingException,
		InvalidAlgorithmParameterException
	{
		final String S_ProcName = "decryptWithClientPrivateKey";

		if( sessionKey == null ) {
			throw new CFLibUsageException( getClass(),
				S_ProcName,
				"Session key must be initialized by initSessionKey()" );
		}

		Cipher cipher = Cipher.getInstance( "AES/CBC/PKCS5Padding" );
		if( cipher == null ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				0,
				"cipher" );
		}

		cipher.init( Cipher.DECRYPT_MODE, sessionKey, ivspec );
		
		byte decrypted[] = cipher.doFinal( value );

		return( decrypted );
	}

	// Session keys and accessors

	// Encryption Support

	// Device name and key
	private String deviceName = null;
	private PublicKey devicePublicKey = null;
	private PrivateKey devicePrivateKey = null;

	public String getDeviceName() {
		return( deviceName );
	}
	
	public void setDeviceName( String value ) {
		deviceName = value;
	}
	
	public PrivateKey getDevicePrivateKey() {
		return( devicePrivateKey );
	}
	
	public void setDevicePrivateKey( PrivateKey value ) {
		devicePrivateKey = value;
	}
	
	public PublicKey getDevicePublicKey() {
		return( devicePublicKey );
	}
	
	public void setDevicePublicKey( PublicKey value ) {
		devicePublicKey = value;
	}

	public byte[] getEncodedDevicePublicKey()
	throws NoSuchAlgorithmException,
		NoSuchPaddingException,
		InvalidKeyException,
		IllegalBlockSizeException
	{
		final String S_ProcName = "getEncodedDevicePublicKey";

		if( devicePublicKey == null ) {
			throw new CFLibUsageException( getClass(),
				S_ProcName,
				"Device keys must be initialized by createDeviceKeys() or loadDeviceKeys()" );
		}

		byte encoded[] = devicePublicKey.getEncoded();
		
		return( encoded );
	}

	public byte[] encryptWithDevicePrivateKey( byte value[] )
	throws InvalidKeyException,
		NoSuchAlgorithmException,
		NoSuchPaddingException,
		IllegalBlockSizeException,
		BadPaddingException
	{
		final String S_ProcName = "encryptWithDevicePrivateKey";

		if( devicePrivateKey == null ) {
			throw new CFLibUsageException( getClass(),
				S_ProcName,
				"Device keys must be initialized by createDeviceKeys() or loadDeviceKeys()" );
		}

		Cipher cipher = Cipher.getInstance( "RSA/ECB/PKCS1Padding" );
		if( cipher == null ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				0,
				"cipher" );
		}

		cipher.init( Cipher.ENCRYPT_MODE, devicePrivateKey );

		byte encrypted[] = cipher.doFinal( value );

		return( encrypted );
	}

	// Request transmitter API; you need to overload this in a subclass
	
	public String sendReceive( String value ) {
		final String S_ProcName = "sendReceive";
		throw new CFLibMustOverrideException( getClass(),
			S_ProcName );
	}

	// Issue a server information query and process the response

	public CFTipServerInfo requestServerInfo()
	throws InvalidKeyException,
		NoSuchAlgorithmException,
		NoSuchPaddingException,
		InvalidKeySpecException
	{
		final String S_ProcName = "requestServerInfo";
		final String msg =
				"<?xml version=\"1.0\" encoding=\"utf-8\"?>\n"
			+	"<CFTIPEnvelope\n"
			+	"\t\txmlns=\"uri://org.msscf.msscf/cftipenvelope\"\n"
			+	"\t\txmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n"
			+	"\t\txmlns:xs=\"http://www.w3.org/2001/XMLSchema\"\n"
			+	"\t\txsi:schemaLocation=\"uri://org.msscf.msscf/cftipenvelope http://gitlab.marhome.server:8088/msscf/2.0.13/xsd/cftip-2.13-envelope.xsd\" >\n"
			+	"\t<QueryServerInfo />\n"
			+	"</CFTIPEnvelope>\n";
		String response = sendReceive( msg );
		if( ( response == null ) || ( response.length() <= 0 ) ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				0,
				"response" );
		}
		parseStringContents( response );
		if( serverInfo == null ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				0,
				"serverInfo" );
		}
		String encodedServerKey = serverInfo.getServerLoginKey();
		byte decodedServerKey[] = Base64.decodeBase64( encodedServerKey );
		serverInfo.setEncodedServerPublicKey( decodedServerKey );
		return( serverInfo );
	}

	// Issue a login request and process the response
	
	public void issueLoginRequest( String body )
	throws InvalidKeyException,
		NoSuchAlgorithmException,
		NoSuchPaddingException,
		IllegalBlockSizeException,
		BadPaddingException,
		InvalidAlgorithmParameterException
	{
		final String S_ProcName = "issueLoginRequest";

		if( responseHandler == null ) {
			throw new CFLibUsageException( getClass(),
				S_ProcName,
				"Response handler must be set first by setResponseHandler()" );
		}

		if( serverInfo == null ) {
			throw new CFLibUsageException( getClass(),
				S_ProcName,
				"Server info must be queried first by requestServerInfo()" );
		}

		if( ( body == null ) || ( body.length() <= 0 ) ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				1,
				"body" );
		}

		SecureRandom random = new SecureRandom();
		byte iv[] = new byte[16];
		random.nextBytes( iv );
		byte[] base64IV = Base64.encodeBase64( iv );
		String stringIV = new String( base64IV );
		IvParameterSpec ivspec = new IvParameterSpec( iv );
		
		byte[] encodedSessionKey = getEncodedSessionKey();
		byte[] encryptedSessionKey = serverInfo.encryptWithServerPublicKey( encodedSessionKey );
		byte[] base64SessionKey = Base64.encodeBase64( encryptedSessionKey );
		String stringSessionKey = new String( base64SessionKey );

		byte bodyBytes[] = body.getBytes();
		byte serverEncrypted[] = encryptWithSessionKey( ivspec, bodyBytes );
		byte base64Encrypted[] = Base64.encodeBase64( serverEncrypted );
		String encoded = new String( base64Encrypted );

		final String msg =
				"<?xml version=\"1.0\" encoding=\"utf-8\"?>\n"
			+	"<CFTIPEnvelope\n"
			+	"\t\txmlns=\"uri://org.msscf.msscf/cftipenvelope\"\n"
			+	"\t\txmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n"
			+	"\t\txmlns:xs=\"http://www.w3.org/2001/XMLSchema\"\n"
			+	"\t\txsi:schemaLocation=\"uri://org.msscf.msscf/cftipenvelope http://gitlab.markhome.server:8088/msscf/2.0.13/xsd/cftip-envelope.xsd\" >\n"
			+	"\t<LoginRequest MessageIV=\"" + stringIV + "\" AES256Key=\"" + stringSessionKey + "\" Payload=\"" + encoded + "\" />\n"
			+	"</CFTIPEnvelope>\n";
		String response = sendReceive( msg );
		if( ( response == null ) || ( response.length() <= 0 ) ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				0,
				"response" );
		}
		byte responseBytes[] = Base64.decodeBase64( response );
		byte decrypted[] = decryptWithSessionKey( ivspec, responseBytes );
		String decryptedResponse = new String( decrypted );
		responseHandler.parseStringContents( decryptedResponse );
	}

	// Issue an application request and process the response
	
	public void issueAppRequest( String body )
	throws InvalidKeyException,
		NoSuchAlgorithmException,
		NoSuchPaddingException,
		IllegalBlockSizeException,
		BadPaddingException,
		InvalidAlgorithmParameterException
	{
		final String S_ProcName = "issueAppRequest";

		if( responseHandler == null ) {
			throw new CFLibUsageException( getClass(),
				S_ProcName,
				"Response handler must be set first by setResponseHandler()" );
		}

		if( serverInfo == null ) {
			throw new CFLibUsageException( getClass(),
				S_ProcName,
				"Server info must be queried first by requestServerInfo()" );
		}

		if( sessionKey == null ) {
			throw new CFLibUsageException( getClass(),
				S_ProcName,
				"Session key must be set first by logging in" );
		}

		if( ( body == null ) || ( body.length() <= 0 ) ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				1,
				"body" );
		}

		SecureRandom random = new SecureRandom();
		byte iv[] = new byte[16];
		random.nextBytes( iv );
		byte[] base64IV = Base64.encodeBase64( iv );
		String stringIV = new String( base64IV );
		IvParameterSpec ivspec = new IvParameterSpec( iv );

		byte bodyBytes[] = body.getBytes();
		byte serverEncrypted[] = encryptWithSessionKey( ivspec, bodyBytes );
		byte base64Encrypted[] = Base64.encodeBase64( serverEncrypted );
		String encoded = new String( base64Encrypted );

		final String msg =
				"<?xml version=\"1.0\" encoding=\"utf-8\"?>\n"
			+	"<CFTIPEnvelope\n"
			+	"\t\txmlns=\"uri://org.msscf.msscf/cftipenvelope\"\n"
			+	"\t\txmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n"
			+	"\t\txmlns:xs=\"http://www.w3.org/2001/XMLSchema\"\n"
			+	"\t\txsi:schemaLocation=\"uri://org.msscf.msscf/cftipenvelope http://gitlab.markhome.server:8088/msscf/2.0.13/xsd/cftip-2.13-envelope.xsd\" >\n"
			+	"\t<AppRequest MessageIV=\"" + stringIV + "\" Payload=\"" + encoded + "\" />\n"
			+	"</CFTIPEnvelope>\n";
		String response = sendReceive( msg );
		if( ( response == null ) || ( response.length() <= 0 ) ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				0,
				"response" );
		}
		byte responseBytes[] = Base64.decodeBase64( response );
		byte decrypted[] = decryptWithSessionKey( ivspec, responseBytes );
		String decryptedResponse = new String( decrypted );
		responseHandler.parseStringContents( decryptedResponse );
	}
	
	// Element Handler instances

	private CFTipSaxServerInfoRootHandler saxServerInfoRootHandler = null;
	private CFTipSaxServerInfoDocHandler saxServerInfoDocHandler = null;
	private CFTipAltSchemaEltHandler altSchemaEltHandler = null;
	
	// Element Handler Resolver Factories

	protected CFTipAltSchemaEltHandler getAltSchemaEltHandler() {
		if( altSchemaEltHandler == null ) {
			altSchemaEltHandler = new CFTipAltSchemaEltHandler( this );
		}
		return( altSchemaEltHandler );
	}

	protected CFTipSaxServerInfoDocHandler getSaxServerInfoDocHandler() {
		if( saxServerInfoDocHandler == null ) {
			saxServerInfoDocHandler = new CFTipSaxServerInfoDocHandler( this );
			saxServerInfoDocHandler.addElementHandler( "AltSchema", getAltSchemaEltHandler() );
		}
		return( saxServerInfoDocHandler );
	}

	// Root Element Handler Resolver Factory

	protected CFTipSaxServerInfoRootHandler getSaxRqstRootHandler() {
		if( saxServerInfoRootHandler == null ) {
			saxServerInfoRootHandler = new CFTipSaxServerInfoRootHandler( this );
			saxServerInfoRootHandler.addElementHandler( "CFTipServerInfo", getSaxServerInfoDocHandler() );
		}
		return( saxServerInfoRootHandler );
	}

	// Root Element Handler

	/*
	 *	CFTipSaxServerInfoRootHandler XML SAX Root Element Handler implementation
	 */
	public class CFTipSaxServerInfoRootHandler
		extends CFLibXmlCoreElementHandler
	{
		public CFTipSaxServerInfoRootHandler( CFTipClientHandler xmsgRqstHandler ) {
			super( xmsgRqstHandler );
		}

		public void startElement(
			String		uri,
			String		localName,
			String		qName,
			Attributes	attrs )
		throws SAXException
		{
		}

		public void endElement(
			String		uri,
			String		localName,
			String		qName )
		throws SAXException
		{
		}
	}

	// Document Element Handler

	/*
	 *	CFTipSaxServerInfoDocHandler XML SAX Doc Element Handler implementation
	 */
	public class CFTipSaxServerInfoDocHandler
		extends CFLibXmlCoreElementHandler
	{
		public CFTipSaxServerInfoDocHandler( CFTipClientHandler clientHandler ) {
			super( clientHandler );
		}

		public void startElement(
			String		uri,
			String		localName,
			String		qName,
			Attributes	attrs )
		throws SAXException
		{
			final String S_ProcName = "startElement";
			final String S_LocalName = "LocalName";

			CFTipClientHandler clientHandler = (CFTipClientHandler)getParser();
			if( clientHandler == null ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"getParser()" );
			}

			try {
				// Common XML Attributes
				String	attrId = null;
				// Request Attributes
				String	attrClusterURL = null;
				String	attrClusterDescr = null;
				String	attrSchemaName = null;
				String	attrSchemaDescr = null;
				String	attrServerLoginKey = null;
				// Attribute Extraction
				String	attrLocalName;
				int		numAttrs;
				int		idxAttr;

				assert qName.equals( "CFTipServerInfo" );

				// Extract Attributes
				numAttrs = attrs.getLength();
				for( idxAttr = 0; idxAttr < numAttrs; idxAttr++ ) {
					attrLocalName = attrs.getLocalName( idxAttr );
					if( attrLocalName.equals( "Id" ) ) {
						if( attrId != null ) {
							throw new CFLibUniqueIndexViolationException( getClass(),
								S_ProcName,
								S_LocalName,
								attrLocalName );
						}
						attrId = attrs.getValue( idxAttr );
					}
					else if( attrLocalName.equals( "ClusterURL" ) ) {
						if( attrClusterURL != null ) {
							throw new CFLibUniqueIndexViolationException( getClass(),
								S_ProcName,
								S_LocalName,
								attrLocalName );
						}
						attrClusterURL = attrs.getValue( idxAttr );
					}
					else if( attrLocalName.equals( "ClusterDescr" ) ) {
						if( attrClusterDescr != null ) {
							throw new CFLibUniqueIndexViolationException( getClass(),
								S_ProcName,
								S_LocalName,
								attrLocalName );
						}
						attrClusterDescr = attrs.getValue( idxAttr );
					}
					else if( attrLocalName.equals( "SchemaName" ) ) {
						if( attrSchemaName != null ) {
							throw new CFLibUniqueIndexViolationException( getClass(),
								S_ProcName,
								S_LocalName,
								attrLocalName );
						}
						attrSchemaName = attrs.getValue( idxAttr );
					}
					else if( attrLocalName.equals( "SchemaDescr" ) ) {
						if( attrSchemaDescr != null ) {
							throw new CFLibUniqueIndexViolationException( getClass(),
								S_ProcName,
								S_LocalName,
								attrLocalName );
						}
						attrSchemaDescr = attrs.getValue( idxAttr );
					}
					else if( attrLocalName.equals( "ServerLoginKey" ) ) {
						if( attrServerLoginKey != null ) {
							throw new CFLibUniqueIndexViolationException( getClass(),
								S_ProcName,
								S_LocalName,
								attrLocalName );
						}
						attrServerLoginKey = attrs.getValue( idxAttr );
					}
					else if( attrLocalName.equals( "schemaLocation" ) ) {
						// ignored
					}
					else {
						throw new CFLibUnrecognizedAttributeException( getClass(),
							S_ProcName,
							getParser().getLocationInfo(),
							attrLocalName );
					}
				}

				// Verify that required attributes were provided

				if( ( attrClusterURL == null ) || ( attrClusterURL.length() <= 0 ) ) {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"ClusterURL" );
				}

				if( ( attrClusterDescr == null ) || ( attrClusterDescr.length() <= 0 ) ) {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"ClusterDescr" );
				}

				if( ( attrSchemaName == null ) || ( attrSchemaName.length() <= 0 ) ) {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"SchemaName" );
				}

				if( ( attrSchemaDescr == null ) || ( attrSchemaDescr.length() <= 0 ) ) {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"SchemaDescr" );
				}

				if( ( attrServerLoginKey == null ) || ( attrServerLoginKey.length() <= 0 ) ) {
					throw new CFLibNullArgumentException( getClass(),
						S_ProcName,
						0,
						"ServerLoginKey" );
				}

				// Initialize a ServerInfo object with the attributes
				
				CFTipServerInfo info = new CFTipServerInfo();
				info.setClusterURL( attrClusterURL );
				info.setClusterDescr( attrClusterDescr );
				info.setSchemaName( attrSchemaName );
				info.setSchemaDescr( attrSchemaDescr );
				info.setServerLoginKey( attrServerLoginKey );

				clientHandler.setServerInfo( info );
			}
			catch( RuntimeException e ) {
				clientHandler.setServerInfo( null );
				throw( e );
			}
			catch( Error e ) {
				clientHandler.setServerInfo( null );
				throw( e );
			}
		}

		public void endElement(
			String		uri,
			String		localName,
			String		qName )
		throws SAXException
		{
		}
	}

	// AltSchemaElt Handler

	public class CFTipAltSchemaEltHandler
		extends CFLibXmlCoreElementHandler
	{
		public CFTipAltSchemaEltHandler( CFTipClientHandler clientHandler ) {
			super( clientHandler );
		}

		public void startElement(
			String		uri,
			String		localName,
			String		qName,
			Attributes	attrs )
		throws SAXException
		{
			final String S_ProcName = "startElement";
			final String S_LocalName = "LocalName";

			CFTipClientHandler clientHandler = (CFTipClientHandler)getParser();
			if( clientHandler == null ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"getParser()" );
			}

			// Common XML Attributes
			String	attrId = null;
			// Request Attributes
			String	attrSchemaName = null;
			String	attrSchemaDescr = null;
			// Attribute Extraction
			String	attrLocalName;
			int		numAttrs;
			int		idxAttr;

			assert qName.equals( "AltSchema" );

			// Extract Attributes
			numAttrs = attrs.getLength();
			for( idxAttr = 0; idxAttr < numAttrs; idxAttr++ ) {
				attrLocalName = attrs.getLocalName( idxAttr );
				if( attrLocalName.equals( "Id" ) ) {
					if( attrId != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrId = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SchemaName" ) ) {
					if( attrSchemaName != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSchemaName = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "SchemaDescr" ) ) {
					if( attrSchemaDescr != null ) {
						throw new CFLibUniqueIndexViolationException( getClass(),
							S_ProcName,
							S_LocalName,
							attrLocalName );
					}
					attrSchemaDescr = attrs.getValue( idxAttr );
				}
				else if( attrLocalName.equals( "schemaLocation" ) ) {
					// ignored
				}
				else {
					throw new CFLibUnrecognizedAttributeException( getClass(),
						S_ProcName,
						getParser().getLocationInfo(),
						attrLocalName );
				}
			}

			// Verify that required attributes were provided

			if( ( attrSchemaName == null ) || ( attrSchemaName.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"SchemaName" );
			}

			if( ( attrSchemaDescr == null ) || ( attrSchemaDescr.length() <= 0 ) ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					0,
					"SchemaDescr" );
			}

			// Add the alternate schema to the server information
			
			clientHandler.getServerInfo().addAltSchema( attrSchemaName, attrSchemaDescr );
		}

		public void endElement(
			String		uri,
			String		localName,
			String		qName )
		throws SAXException
		{
		}
	}

	// Parse XML string contents

	public void parseStringContents( String str ) {
		setServerInfo( null );
		try {
			super.parseStringContents( str );
		}
		catch( CFLibRuntimeException e ) {
			setServerInfo( null );
			throw( e );
		}
		catch( RuntimeException e ) {
			setServerInfo( null );
			throw( e );
		}
		catch( Exception e ) {
			setServerInfo( null );
			throw( e );
		}
	}

	// Parse a URL

	public void parse( String url ) {
		setServerInfo( null );
		try {
			super.parse( url );
		}
		catch( CFLibRuntimeException e ) {
			setServerInfo( null );
			throw( e );
		}
		catch( RuntimeException e ) {
			setServerInfo( null );
			throw( e );
		}
		catch( Exception e ) {
			setServerInfo( null );
			throw( e );
		}
	}

	// Parse a file

	public void parseFile( String url ) {
		setServerInfo( null );
		try {
			super.parse( url );
		}
		catch( CFLibRuntimeException e ) {
			setServerInfo( null );
			throw( e );
		}
		catch( RuntimeException e ) {
			setServerInfo( null );
			throw( e );
		}
		catch( Exception e ) {
			setServerInfo( null );
			throw( e );
		}
	}
}
