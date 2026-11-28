// Description: Java 25 XML SAX Parser for InterNet.

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
 *	
 */

package server.markhome.giai.v1_1.secure.securesaxloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.reflect.*;
import java.math.*;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.*;
import java.text.*;
import java.util.*;
import javax.naming.*;
import javax.sql.*;
import org.apache.commons.codec.binaryCFCore64;
import org.xml.sax.*;

import server.markhome.cf.*;
import server.markhome.cf.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;

public class InterNetSaxLoader
	extends CFLibXmlCoreSaxParser
	implements ContentHandler
{

	// The namespace URI of the supported schema
	public final static String	SCHEMA_XMLNS = "http://giai.markhome.server/giai/v1_1/xsd/internet-structured.xsd";

	// The source for loading the supported schema
	public final static String	SCHEMA_URI = "http://giai.markhome.server/giai/v1_1/xsd/internet-structured.xsd";
	public final static String	SCHEMA_ROOT_URI = "http://giai.markhome.server/giai/v1_1/xsd/internet-structured.xsd";
	public final static String SECURE_XMLNS = "http://giai.markhome.server/giai/v1_1/xsd/secure-structured.xsd";
	public final static String SECURE_URI = "http://giai.markhome.server/giai/v1_1/xsd/secure-structured.xsd";
	public final static String SECURE_ROOT_URI = "http://giai.markhome.server/giai/v1_1/xsd/secure-structured.xsd";


	// The schema instance to load in to

	private IInterNetSchemaObj schemaObj = null;

	// The cluster to use for loading

	private ISecureClusterObj useCluster = null;

	public ISecureClusterObj getUseCluster() {
		return( useCluster );
	}

	public void setUseCluster( ISecureClusterObj value ) {
		useCluster = value;
	}

	// The tenant to use for loading

	private ISecureTenantObj useTenant = null;

	public ISecureTenantObj getUseTenant() {
		return( useTenant );
	}

	public void setUseTenant( ISecureTenantObj value ) {
		useTenant = value;
	}

	// Loader behaviour configuration attributes

	public enum LoaderBehaviourEnum {
		Insert,
		Update,
		Replace
	};
	private LoaderBehaviourEnum clusterLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum iSOCcyLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum iSOCtryLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum iSOCtryCcyLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum iSOCtryLangLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum iSOLangLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum iSOTZoneLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum licenseLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum majorVersionLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum mimeTypeLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum minorVersionLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum secClusGrpLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secClusGrpMembLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secClusRoleLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secClusRoleMembLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secSessionLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secSysGrpLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secSysGrpIncLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secSysGrpMembLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secSysRoleLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secSysRoleEnablesLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secSysRoleMembLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secTentGrpLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secTentGrpMembLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secTentRoleLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secTentRoleMembLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secUserLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secUserEMConfLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secUserPWHistoryLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secUserPWResetLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secUserPasswordLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum subProjectLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum sysClusterLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum tableInfoLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum tenantLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum tldLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum topDomainLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum topProjectLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum uRLProtocolLoaderBehaviour = LoaderBehaviourEnum.Update;


	// Constructors

	public InterNetSaxLoader() {
		super();
		setRootElementHandler( getSaxRootHandler() );
		initParser();
	}

	public InterNetSaxLoader( ICFLibMessageLog logger ) {
		super( logger );
		setRootElementHandler( getSaxRootHandler() );
		initParser();
	}

	// Element Handler instances

	private InterNetSaxLoaderCluster clusterHandler = null;
	private InterNetSaxLoaderISOCcy iSOCcyHandler = null;
	private InterNetSaxLoaderISOCtry iSOCtryHandler = null;
	private InterNetSaxLoaderISOCtryCcy iSOCtryCcyHandler = null;
	private InterNetSaxLoaderISOCtryLang iSOCtryLangHandler = null;
	private InterNetSaxLoaderISOLang iSOLangHandler = null;
	private InterNetSaxLoaderISOTZone iSOTZoneHandler = null;
	private InterNetSaxLoaderLicense licenseHandler = null;
	private InterNetSaxLoaderMajorVersion majorVersionHandler = null;
	private InterNetSaxLoaderMimeType mimeTypeHandler = null;
	private InterNetSaxLoaderMinorVersion minorVersionHandler = null;
	private InterNetSaxLoaderSecClusGrp secClusGrpHandler = null;
	private InterNetSaxLoaderSecClusGrpMemb secClusGrpMembHandler = null;
	private InterNetSaxLoaderSecClusRole secClusRoleHandler = null;
	private InterNetSaxLoaderSecClusRoleMemb secClusRoleMembHandler = null;
	private InterNetSaxLoaderSecSession secSessionHandler = null;
	private InterNetSaxLoaderSecSysGrp secSysGrpHandler = null;
	private InterNetSaxLoaderSecSysGrpInc secSysGrpIncHandler = null;
	private InterNetSaxLoaderSecSysGrpMemb secSysGrpMembHandler = null;
	private InterNetSaxLoaderSecSysRole secSysRoleHandler = null;
	private InterNetSaxLoaderSecSysRoleEnables secSysRoleEnablesHandler = null;
	private InterNetSaxLoaderSecSysRoleMemb secSysRoleMembHandler = null;
	private InterNetSaxLoaderSecTentGrp secTentGrpHandler = null;
	private InterNetSaxLoaderSecTentGrpMemb secTentGrpMembHandler = null;
	private InterNetSaxLoaderSecTentRole secTentRoleHandler = null;
	private InterNetSaxLoaderSecTentRoleMemb secTentRoleMembHandler = null;
	private InterNetSaxLoaderSecUser secUserHandler = null;
	private InterNetSaxLoaderSecUserEMConf secUserEMConfHandler = null;
	private InterNetSaxLoaderSecUserPWHistory secUserPWHistoryHandler = null;
	private InterNetSaxLoaderSecUserPWReset secUserPWResetHandler = null;
	private InterNetSaxLoaderSecUserPassword secUserPasswordHandler = null;
	private InterNetSaxLoaderSubProject subProjectHandler = null;
	private InterNetSaxLoaderSysCluster sysClusterHandler = null;
	private InterNetSaxLoaderTableInfo tableInfoHandler = null;
	private InterNetSaxLoaderTenant tenantHandler = null;
	private InterNetSaxLoaderTld tldHandler = null;
	private InterNetSaxLoaderTopDomain topDomainHandler = null;
	private InterNetSaxLoaderTopProject topProjectHandler = null;
	private InterNetSaxLoaderURLProtocol uRLProtocolHandler = null;
	private InterNetSaxRootHandler saxRootHandler = null;

	private InterNetSaxDocHandler saxDocHandler = null;

	// Schema object accessors

	// SchemaObj accessors

	public IInterNetSchemaObj getSchemaObj() {
		return( schemaObj );
	}

	public void setSchemaObj( IInterNetSchemaObj value ) {
		schemaObj = value;
	}

	// Element Handler Resolver Factories

	protected InterNetSaxLoaderCluster getClusterHandler() {
		if( clusterHandler == null ) {
			clusterHandler = new InterNetSaxLoaderCluster( this );
			clusterHandler.addElementHandler( "Tenant", getTenantHandler() );
		}
		return( clusterHandler );
	}
	protected InterNetSaxLoaderISOCcy getISOCcyHandler() {
		if( iSOCcyHandler == null ) {
			iSOCcyHandler = new InterNetSaxLoaderISOCcy( this );
		}
		return( iSOCcyHandler );
	}
	protected InterNetSaxLoaderISOCtry getISOCtryHandler() {
		if( iSOCtryHandler == null ) {
			iSOCtryHandler = new InterNetSaxLoaderISOCtry( this );
			iSOCtryHandler.addElementHandler( "ISOCtryCcy", getISOCtryCcyHandler() );
			iSOCtryHandler.addElementHandler( "ISOCtryLang", getISOCtryLangHandler() );
		}
		return( iSOCtryHandler );
	}
	protected InterNetSaxLoaderISOCtryCcy getISOCtryCcyHandler() {
		if( iSOCtryCcyHandler == null ) {
			iSOCtryCcyHandler = new InterNetSaxLoaderISOCtryCcy( this );
		}
		return( iSOCtryCcyHandler );
	}
	protected InterNetSaxLoaderISOCtryLang getISOCtryLangHandler() {
		if( iSOCtryLangHandler == null ) {
			iSOCtryLangHandler = new InterNetSaxLoaderISOCtryLang( this );
		}
		return( iSOCtryLangHandler );
	}
	protected InterNetSaxLoaderISOLang getISOLangHandler() {
		if( iSOLangHandler == null ) {
			iSOLangHandler = new InterNetSaxLoaderISOLang( this );
		}
		return( iSOLangHandler );
	}
	protected InterNetSaxLoaderISOTZone getISOTZoneHandler() {
		if( iSOTZoneHandler == null ) {
			iSOTZoneHandler = new InterNetSaxLoaderISOTZone( this );
		}
		return( iSOTZoneHandler );
	}
	protected InterNetSaxLoaderLicense getLicenseHandler() {
		if( licenseHandler == null ) {
			licenseHandler = new InterNetSaxLoaderLicense( this );
		}
		return( licenseHandler );
	}
	protected InterNetSaxLoaderMajorVersion getMajorVersionHandler() {
		if( majorVersionHandler == null ) {
			majorVersionHandler = new InterNetSaxLoaderMajorVersion( this );
			majorVersionHandler.addElementHandler( "MinorVersion", getMinorVersionHandler() );
		}
		return( majorVersionHandler );
	}
	protected InterNetSaxLoaderMimeType getMimeTypeHandler() {
		if( mimeTypeHandler == null ) {
			mimeTypeHandler = new InterNetSaxLoaderMimeType( this );
		}
		return( mimeTypeHandler );
	}
	protected InterNetSaxLoaderMinorVersion getMinorVersionHandler() {
		if( minorVersionHandler == null ) {
			minorVersionHandler = new InterNetSaxLoaderMinorVersion( this );
		}
		return( minorVersionHandler );
	}
	protected InterNetSaxLoaderSecClusGrp getSecClusGrpHandler() {
		if( secClusGrpHandler == null ) {
			secClusGrpHandler = new InterNetSaxLoaderSecClusGrp( this );
		}
		return( secClusGrpHandler );
	}
	protected InterNetSaxLoaderSecClusGrpMemb getSecClusGrpMembHandler() {
		if( secClusGrpMembHandler == null ) {
			secClusGrpMembHandler = new InterNetSaxLoaderSecClusGrpMemb( this );
		}
		return( secClusGrpMembHandler );
	}
	protected InterNetSaxLoaderSecClusRole getSecClusRoleHandler() {
		if( secClusRoleHandler == null ) {
			secClusRoleHandler = new InterNetSaxLoaderSecClusRole( this );
		}
		return( secClusRoleHandler );
	}
	protected InterNetSaxLoaderSecClusRoleMemb getSecClusRoleMembHandler() {
		if( secClusRoleMembHandler == null ) {
			secClusRoleMembHandler = new InterNetSaxLoaderSecClusRoleMemb( this );
		}
		return( secClusRoleMembHandler );
	}
	protected InterNetSaxLoaderSecSession getSecSessionHandler() {
		if( secSessionHandler == null ) {
			secSessionHandler = new InterNetSaxLoaderSecSession( this );
		}
		return( secSessionHandler );
	}
	protected InterNetSaxLoaderSecSysGrp getSecSysGrpHandler() {
		if( secSysGrpHandler == null ) {
			secSysGrpHandler = new InterNetSaxLoaderSecSysGrp( this );
			secSysGrpHandler.addElementHandler( "SecSysGrpInc", getSecSysGrpIncHandler() );
			secSysGrpHandler.addElementHandler( "SecClusGrp", getSecClusGrpHandler() );
			secSysGrpHandler.addElementHandler( "SecTentGrp", getSecTentGrpHandler() );
			secSysGrpHandler.addElementHandler( "SecClusRole", getSecClusRoleHandler() );
			secSysGrpHandler.addElementHandler( "SecTentRole", getSecTentRoleHandler() );
		}
		return( secSysGrpHandler );
	}
	protected InterNetSaxLoaderSecSysGrpInc getSecSysGrpIncHandler() {
		if( secSysGrpIncHandler == null ) {
			secSysGrpIncHandler = new InterNetSaxLoaderSecSysGrpInc( this );
		}
		return( secSysGrpIncHandler );
	}
	protected InterNetSaxLoaderSecSysGrpMemb getSecSysGrpMembHandler() {
		if( secSysGrpMembHandler == null ) {
			secSysGrpMembHandler = new InterNetSaxLoaderSecSysGrpMemb( this );
		}
		return( secSysGrpMembHandler );
	}
	protected InterNetSaxLoaderSecSysRole getSecSysRoleHandler() {
		if( secSysRoleHandler == null ) {
			secSysRoleHandler = new InterNetSaxLoaderSecSysRole( this );
			secSysRoleHandler.addElementHandler( "SecSysRoleEnables", getSecSysRoleEnablesHandler() );
		}
		return( secSysRoleHandler );
	}
	protected InterNetSaxLoaderSecSysRoleEnables getSecSysRoleEnablesHandler() {
		if( secSysRoleEnablesHandler == null ) {
			secSysRoleEnablesHandler = new InterNetSaxLoaderSecSysRoleEnables( this );
		}
		return( secSysRoleEnablesHandler );
	}
	protected InterNetSaxLoaderSecSysRoleMemb getSecSysRoleMembHandler() {
		if( secSysRoleMembHandler == null ) {
			secSysRoleMembHandler = new InterNetSaxLoaderSecSysRoleMemb( this );
		}
		return( secSysRoleMembHandler );
	}
	protected InterNetSaxLoaderSecTentGrp getSecTentGrpHandler() {
		if( secTentGrpHandler == null ) {
			secTentGrpHandler = new InterNetSaxLoaderSecTentGrp( this );
		}
		return( secTentGrpHandler );
	}
	protected InterNetSaxLoaderSecTentGrpMemb getSecTentGrpMembHandler() {
		if( secTentGrpMembHandler == null ) {
			secTentGrpMembHandler = new InterNetSaxLoaderSecTentGrpMemb( this );
		}
		return( secTentGrpMembHandler );
	}
	protected InterNetSaxLoaderSecTentRole getSecTentRoleHandler() {
		if( secTentRoleHandler == null ) {
			secTentRoleHandler = new InterNetSaxLoaderSecTentRole( this );
		}
		return( secTentRoleHandler );
	}
	protected InterNetSaxLoaderSecTentRoleMemb getSecTentRoleMembHandler() {
		if( secTentRoleMembHandler == null ) {
			secTentRoleMembHandler = new InterNetSaxLoaderSecTentRoleMemb( this );
		}
		return( secTentRoleMembHandler );
	}
	protected InterNetSaxLoaderSecUser getSecUserHandler() {
		if( secUserHandler == null ) {
			secUserHandler = new InterNetSaxLoaderSecUser( this );
			secUserHandler.addElementHandler( "SecSession", getSecSessionHandler() );
			secUserHandler.addElementHandler( "SecUserPassword", getSecUserPasswordHandler() );
			secUserHandler.addElementHandler( "SecUserEMConf", getSecUserEMConfHandler() );
			secUserHandler.addElementHandler( "SecUserPWReset", getSecUserPWResetHandler() );
		}
		return( secUserHandler );
	}
	protected InterNetSaxLoaderSecUserEMConf getSecUserEMConfHandler() {
		if( secUserEMConfHandler == null ) {
			secUserEMConfHandler = new InterNetSaxLoaderSecUserEMConf( this );
		}
		return( secUserEMConfHandler );
	}
	protected InterNetSaxLoaderSecUserPWHistory getSecUserPWHistoryHandler() {
		if( secUserPWHistoryHandler == null ) {
			secUserPWHistoryHandler = new InterNetSaxLoaderSecUserPWHistory( this );
		}
		return( secUserPWHistoryHandler );
	}
	protected InterNetSaxLoaderSecUserPWReset getSecUserPWResetHandler() {
		if( secUserPWResetHandler == null ) {
			secUserPWResetHandler = new InterNetSaxLoaderSecUserPWReset( this );
		}
		return( secUserPWResetHandler );
	}
	protected InterNetSaxLoaderSecUserPassword getSecUserPasswordHandler() {
		if( secUserPasswordHandler == null ) {
			secUserPasswordHandler = new InterNetSaxLoaderSecUserPassword( this );
		}
		return( secUserPasswordHandler );
	}
	protected InterNetSaxLoaderSubProject getSubProjectHandler() {
		if( subProjectHandler == null ) {
			subProjectHandler = new InterNetSaxLoaderSubProject( this );
			subProjectHandler.addElementHandler( "MajorVersion", getMajorVersionHandler() );
		}
		return( subProjectHandler );
	}
	protected InterNetSaxLoaderSysCluster getSysClusterHandler() {
		if( sysClusterHandler == null ) {
			sysClusterHandler = new InterNetSaxLoaderSysCluster( this );
		}
		return( sysClusterHandler );
	}
	protected InterNetSaxLoaderTableInfo getTableInfoHandler() {
		if( tableInfoHandler == null ) {
			tableInfoHandler = new InterNetSaxLoaderTableInfo( this );
		}
		return( tableInfoHandler );
	}
	protected InterNetSaxLoaderTenant getTenantHandler() {
		if( tenantHandler == null ) {
			tenantHandler = new InterNetSaxLoaderTenant( this );
			tenantHandler.addElementHandler( "Tld", getTldHandler() );
		}
		return( tenantHandler );
	}
	protected InterNetSaxLoaderTld getTldHandler() {
		if( tldHandler == null ) {
			tldHandler = new InterNetSaxLoaderTld( this );
			tldHandler.addElementHandler( "TopDomain", getTopDomainHandler() );
		}
		return( tldHandler );
	}
	protected InterNetSaxLoaderTopDomain getTopDomainHandler() {
		if( topDomainHandler == null ) {
			topDomainHandler = new InterNetSaxLoaderTopDomain( this );
			topDomainHandler.addElementHandler( "TopProject", getTopProjectHandler() );
			topDomainHandler.addElementHandler( "License", getLicenseHandler() );
		}
		return( topDomainHandler );
	}
	protected InterNetSaxLoaderTopProject getTopProjectHandler() {
		if( topProjectHandler == null ) {
			topProjectHandler = new InterNetSaxLoaderTopProject( this );
			topProjectHandler.addElementHandler( "SubProject", getSubProjectHandler() );
		}
		return( topProjectHandler );
	}
	protected InterNetSaxLoaderURLProtocol getURLProtocolHandler() {
		if( uRLProtocolHandler == null ) {
			uRLProtocolHandler = new InterNetSaxLoaderURLProtocol( this );
		}
		return( uRLProtocolHandler );
	}
	// Root Element Handler Resolver Factory

	protected InterNetSaxRootHandler getSaxRootHandler() {
		if( saxRootHandler == null ) {
			saxRootHandler = new InterNetSaxRootHandler( this );
			saxRootHandler.addElementHandler( "InterNet", getSaxDocHandler() );
			saxRootHandler.addElementHandler( "Secure", getSaxDocHandler() );
		}
		return( saxRootHandler );
	}

	// Root Element Handler

	/*
	 *	InterNetSaxRootHandler XML SAX Root Element Handler implementation
	 */
	public class InterNetSaxRootHandler
		extends CFLibXmlCoreElementHandler
	{
		public InterNetSaxRootHandler( InterNetSaxLoader saxLoader ) {
			super( saxLoader );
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

	// Document Element Handler Resolver Factory

	protected InterNetSaxDocHandler getSaxDocHandler() {
		if( saxDocHandler == null ) {
			saxDocHandler = new InterNetSaxDocHandler( this );
			saxDocHandler.addElementHandler( "Cluster", getClusterHandler() );
			saxDocHandler.addElementHandler( "ISOCcy", getISOCcyHandler() );
			saxDocHandler.addElementHandler( "ISOCtry", getISOCtryHandler() );
			saxDocHandler.addElementHandler( "ISOLang", getISOLangHandler() );
			saxDocHandler.addElementHandler( "ISOTZone", getISOTZoneHandler() );
			saxDocHandler.addElementHandler( "MimeType", getMimeTypeHandler() );
			saxDocHandler.addElementHandler( "SecSysGrp", getSecSysGrpHandler() );
			saxDocHandler.addElementHandler( "SecSysRole", getSecSysRoleHandler() );
			saxDocHandler.addElementHandler( "SecUser", getSecUserHandler() );
			saxDocHandler.addElementHandler( "SecUserPWHistory", getSecUserPWHistoryHandler() );
			saxDocHandler.addElementHandler( "TableInfo", getTableInfoHandler() );
			saxDocHandler.addElementHandler( "URLProtocol", getURLProtocolHandler() );
		}
		return( saxDocHandler );
	}

	// Document Element Handler

	/*
	 *	InterNetSaxDocHandler XML SAX Doc Element Handler implementation
	 */
	public class InterNetSaxDocHandler
		extends CFLibXmlCoreElementHandler
	{
		public InterNetSaxDocHandler( InterNetSaxLoader saxLoader ) {
			super( saxLoader );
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

	// Loader behaviour configuration accessors

	public LoaderBehaviourEnum getClusterLoaderBehaviour() {
		return( clusterLoaderBehaviour );
	}

	public void setClusterLoaderBehaviour( LoaderBehaviourEnum value ) {
		clusterLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getISOCcyLoaderBehaviour() {
		return( iSOCcyLoaderBehaviour );
	}

	public void setISOCcyLoaderBehaviour( LoaderBehaviourEnum value ) {
		iSOCcyLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getISOCtryLoaderBehaviour() {
		return( iSOCtryLoaderBehaviour );
	}

	public void setISOCtryLoaderBehaviour( LoaderBehaviourEnum value ) {
		iSOCtryLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getISOCtryCcyLoaderBehaviour() {
		return( iSOCtryCcyLoaderBehaviour );
	}

	public void setISOCtryCcyLoaderBehaviour( LoaderBehaviourEnum value ) {
		iSOCtryCcyLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getISOCtryLangLoaderBehaviour() {
		return( iSOCtryLangLoaderBehaviour );
	}

	public void setISOCtryLangLoaderBehaviour( LoaderBehaviourEnum value ) {
		iSOCtryLangLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getISOLangLoaderBehaviour() {
		return( iSOLangLoaderBehaviour );
	}

	public void setISOLangLoaderBehaviour( LoaderBehaviourEnum value ) {
		iSOLangLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getISOTZoneLoaderBehaviour() {
		return( iSOTZoneLoaderBehaviour );
	}

	public void setISOTZoneLoaderBehaviour( LoaderBehaviourEnum value ) {
		iSOTZoneLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getLicenseLoaderBehaviour() {
		return( licenseLoaderBehaviour );
	}

	public void setLicenseLoaderBehaviour( LoaderBehaviourEnum value ) {
		licenseLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getMajorVersionLoaderBehaviour() {
		return( majorVersionLoaderBehaviour );
	}

	public void setMajorVersionLoaderBehaviour( LoaderBehaviourEnum value ) {
		majorVersionLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getMimeTypeLoaderBehaviour() {
		return( mimeTypeLoaderBehaviour );
	}

	public void setMimeTypeLoaderBehaviour( LoaderBehaviourEnum value ) {
		mimeTypeLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getMinorVersionLoaderBehaviour() {
		return( minorVersionLoaderBehaviour );
	}

	public void setMinorVersionLoaderBehaviour( LoaderBehaviourEnum value ) {
		minorVersionLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecClusGrpLoaderBehaviour() {
		return( secClusGrpLoaderBehaviour );
	}

	public void setSecClusGrpLoaderBehaviour( LoaderBehaviourEnum value ) {
		secClusGrpLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecClusGrpMembLoaderBehaviour() {
		return( secClusGrpMembLoaderBehaviour );
	}

	public void setSecClusGrpMembLoaderBehaviour( LoaderBehaviourEnum value ) {
		secClusGrpMembLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecClusRoleLoaderBehaviour() {
		return( secClusRoleLoaderBehaviour );
	}

	public void setSecClusRoleLoaderBehaviour( LoaderBehaviourEnum value ) {
		secClusRoleLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecClusRoleMembLoaderBehaviour() {
		return( secClusRoleMembLoaderBehaviour );
	}

	public void setSecClusRoleMembLoaderBehaviour( LoaderBehaviourEnum value ) {
		secClusRoleMembLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecSessionLoaderBehaviour() {
		return( secSessionLoaderBehaviour );
	}

	public void setSecSessionLoaderBehaviour( LoaderBehaviourEnum value ) {
		secSessionLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecSysGrpLoaderBehaviour() {
		return( secSysGrpLoaderBehaviour );
	}

	public void setSecSysGrpLoaderBehaviour( LoaderBehaviourEnum value ) {
		secSysGrpLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecSysGrpIncLoaderBehaviour() {
		return( secSysGrpIncLoaderBehaviour );
	}

	public void setSecSysGrpIncLoaderBehaviour( LoaderBehaviourEnum value ) {
		secSysGrpIncLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecSysGrpMembLoaderBehaviour() {
		return( secSysGrpMembLoaderBehaviour );
	}

	public void setSecSysGrpMembLoaderBehaviour( LoaderBehaviourEnum value ) {
		secSysGrpMembLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecSysRoleLoaderBehaviour() {
		return( secSysRoleLoaderBehaviour );
	}

	public void setSecSysRoleLoaderBehaviour( LoaderBehaviourEnum value ) {
		secSysRoleLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecSysRoleEnablesLoaderBehaviour() {
		return( secSysRoleEnablesLoaderBehaviour );
	}

	public void setSecSysRoleEnablesLoaderBehaviour( LoaderBehaviourEnum value ) {
		secSysRoleEnablesLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecSysRoleMembLoaderBehaviour() {
		return( secSysRoleMembLoaderBehaviour );
	}

	public void setSecSysRoleMembLoaderBehaviour( LoaderBehaviourEnum value ) {
		secSysRoleMembLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecTentGrpLoaderBehaviour() {
		return( secTentGrpLoaderBehaviour );
	}

	public void setSecTentGrpLoaderBehaviour( LoaderBehaviourEnum value ) {
		secTentGrpLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecTentGrpMembLoaderBehaviour() {
		return( secTentGrpMembLoaderBehaviour );
	}

	public void setSecTentGrpMembLoaderBehaviour( LoaderBehaviourEnum value ) {
		secTentGrpMembLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecTentRoleLoaderBehaviour() {
		return( secTentRoleLoaderBehaviour );
	}

	public void setSecTentRoleLoaderBehaviour( LoaderBehaviourEnum value ) {
		secTentRoleLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecTentRoleMembLoaderBehaviour() {
		return( secTentRoleMembLoaderBehaviour );
	}

	public void setSecTentRoleMembLoaderBehaviour( LoaderBehaviourEnum value ) {
		secTentRoleMembLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecUserLoaderBehaviour() {
		return( secUserLoaderBehaviour );
	}

	public void setSecUserLoaderBehaviour( LoaderBehaviourEnum value ) {
		secUserLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecUserEMConfLoaderBehaviour() {
		return( secUserEMConfLoaderBehaviour );
	}

	public void setSecUserEMConfLoaderBehaviour( LoaderBehaviourEnum value ) {
		secUserEMConfLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecUserPWHistoryLoaderBehaviour() {
		return( secUserPWHistoryLoaderBehaviour );
	}

	public void setSecUserPWHistoryLoaderBehaviour( LoaderBehaviourEnum value ) {
		secUserPWHistoryLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecUserPWResetLoaderBehaviour() {
		return( secUserPWResetLoaderBehaviour );
	}

	public void setSecUserPWResetLoaderBehaviour( LoaderBehaviourEnum value ) {
		secUserPWResetLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecUserPasswordLoaderBehaviour() {
		return( secUserPasswordLoaderBehaviour );
	}

	public void setSecUserPasswordLoaderBehaviour( LoaderBehaviourEnum value ) {
		secUserPasswordLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSubProjectLoaderBehaviour() {
		return( subProjectLoaderBehaviour );
	}

	public void setSubProjectLoaderBehaviour( LoaderBehaviourEnum value ) {
		subProjectLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSysClusterLoaderBehaviour() {
		return( sysClusterLoaderBehaviour );
	}

	public void setSysClusterLoaderBehaviour( LoaderBehaviourEnum value ) {
		sysClusterLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getTableInfoLoaderBehaviour() {
		return( tableInfoLoaderBehaviour );
	}

	public void setTableInfoLoaderBehaviour( LoaderBehaviourEnum value ) {
		tableInfoLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getTenantLoaderBehaviour() {
		return( tenantLoaderBehaviour );
	}

	public void setTenantLoaderBehaviour( LoaderBehaviourEnum value ) {
		tenantLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getTldLoaderBehaviour() {
		return( tldLoaderBehaviour );
	}

	public void setTldLoaderBehaviour( LoaderBehaviourEnum value ) {
		tldLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getTopDomainLoaderBehaviour() {
		return( topDomainLoaderBehaviour );
	}

	public void setTopDomainLoaderBehaviour( LoaderBehaviourEnum value ) {
		topDomainLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getTopProjectLoaderBehaviour() {
		return( topProjectLoaderBehaviour );
	}

	public void setTopProjectLoaderBehaviour( LoaderBehaviourEnum value ) {
		topProjectLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getURLProtocolLoaderBehaviour() {
		return( uRLProtocolLoaderBehaviour );
	}

	public void setURLProtocolLoaderBehaviour( LoaderBehaviourEnum value ) {
		uRLProtocolLoaderBehaviour = value;
	}

	// Parse a file

	public void parseFile( String url ) {
		parse( url );
	}
}
