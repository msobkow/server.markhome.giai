// Description: Java 25 XML SAX Parser for GiKb.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation 1.1 Fractal GiKb
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Guided Intelligence Architecture Implementation 1.1 Fractal GiKb.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is available under dual commercial
 *	license from Mark Stephen Sobkow, or under the terms of the GNU General Public License, Version 3
 *	or later with classpath exception.
 *	
 *	Yorkton Code Fractal GiKb is free software: you can redistribute it and/or
 *	modify it under the terms of the GNU General Public License as published by the Free
 *	Software Foundation, either version 3 of the License, or (at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation Fractal GiKb is distributed in the hope that it will be useful,
 *	but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *	PARTICULAR PURPOSE express or implied unless required by Canadian Software Standards or
 *	International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation Fractal GiKb.  If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes,
 *	or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com
 */

package server.markhome.giai.v1_1.gikb.gikbsaxloader;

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
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

public class GiKbSaxLoader
	extends CFLibXmlCoreSaxParser
	implements ContentHandler
{

	// The namespace URI of the supported schema
	public final static String	SCHEMA_XMLNS = "http://giai.markhome.server/giai/v1_1/xsd/gikb-structured.xsd";

	// The source for loading the supported schema
	public final static String	SCHEMA_URI = "http://giai.markhome.server/giai/v1_1/xsd/gikb-structured.xsd";
	public final static String	SCHEMA_ROOT_URI = "http://giai.markhome.server/giai/v1_1/xsd/gikb-structured.xsd";

	// The schema instance to load in to

	private IGiKbSchemaObj schemaObj = null;

	// The cluster to use for loading

	private IGiKbClusterObj useCluster = null;

	public IGiKbClusterObj getUseCluster() {
		return( useCluster );
	}

	public void setUseCluster( IGiKbClusterObj value ) {
		useCluster = value;
	}

	// The tenant to use for loading

	private IGiKbTenantObj useTenant = null;

	public IGiKbTenantObj getUseTenant() {
		return( useTenant );
	}

	public void setUseTenant( IGiKbTenantObj value ) {
		useTenant = value;
	}

	// Loader behaviour configuration attributes

	public enum LoaderBehaviourEnum {
		Insert,
		Update,
		Replace
	};
	private LoaderBehaviourEnum clusterLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum defClassLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum gelBoilerplateLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelBuiltinLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelCacheLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum gelCallLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelConstrainLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelCounterLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelErrorLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelExecutableLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelExpansionLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelInstructionLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelIteratorLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelModifierLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelPopLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelPrefixLineLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelReferenceLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelSequenceLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelSpreadLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelSwitchLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum gelSwitchLimbLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum genBindLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum genFileLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum genItemLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum genIteratorLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum genReferenceLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum genRuleLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum genTruncLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum hostNodeLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum ruleCartLoaderBehaviour = LoaderBehaviourEnum.Replace;
	private LoaderBehaviourEnum ruleTypeLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secAppLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum secDeviceLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secFormLoaderBehaviour = LoaderBehaviourEnum.Update;
	private LoaderBehaviourEnum secGroupLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secGroupFormLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secGrpIncLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secGrpMembLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secSessionLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum secUserLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum sysClusterLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum tSecGroupLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum tSecGrpIncLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum tSecGrpMembLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum tenantLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum toolLoaderBehaviour = LoaderBehaviourEnum.Insert;
	private LoaderBehaviourEnum toolSetLoaderBehaviour = LoaderBehaviourEnum.Insert;


	// Constructors

	public GiKbSaxLoader() {
		super();
		setRootElementHandler( getSaxRootHandler() );
		initParser();
	}

	public GiKbSaxLoader( ICFLibMessageLog logger ) {
		super( logger );
		setRootElementHandler( getSaxRootHandler() );
		initParser();
	}

	// Element Handler instances

	private GiKbSaxLoaderCluster clusterHandler = null;
	private GiKbSaxLoaderDefClass defClassHandler = null;
	private GiKbSaxLoaderGelBoilerplate gelBoilerplateHandler = null;
	private GiKbSaxLoaderGelBuiltin gelBuiltinHandler = null;
	private GiKbSaxLoaderGelCache gelCacheHandler = null;
	private GiKbSaxLoaderGelCall gelCallHandler = null;
	private GiKbSaxLoaderGelConstrain gelConstrainHandler = null;
	private GiKbSaxLoaderGelCounter gelCounterHandler = null;
	private GiKbSaxLoaderGelError gelErrorHandler = null;
	private GiKbSaxLoaderGelExecutable gelExecutableHandler = null;
	private GiKbSaxLoaderGelExpansion gelExpansionHandler = null;
	private GiKbSaxLoaderGelInstruction gelInstructionHandler = null;
	private GiKbSaxLoaderGelIterator gelIteratorHandler = null;
	private GiKbSaxLoaderGelModifier gelModifierHandler = null;
	private GiKbSaxLoaderGelPop gelPopHandler = null;
	private GiKbSaxLoaderGelPrefixLine gelPrefixLineHandler = null;
	private GiKbSaxLoaderGelReference gelReferenceHandler = null;
	private GiKbSaxLoaderGelSequence gelSequenceHandler = null;
	private GiKbSaxLoaderGelSpread gelSpreadHandler = null;
	private GiKbSaxLoaderGelSwitch gelSwitchHandler = null;
	private GiKbSaxLoaderGelSwitchLimb gelSwitchLimbHandler = null;
	private GiKbSaxLoaderGenBind genBindHandler = null;
	private GiKbSaxLoaderGenFile genFileHandler = null;
	private GiKbSaxLoaderGenItem genItemHandler = null;
	private GiKbSaxLoaderGenIterator genIteratorHandler = null;
	private GiKbSaxLoaderGenReference genReferenceHandler = null;
	private GiKbSaxLoaderGenRule genRuleHandler = null;
	private GiKbSaxLoaderGenTrunc genTruncHandler = null;
	private GiKbSaxLoaderHostNode hostNodeHandler = null;
	private GiKbSaxLoaderRuleCart ruleCartHandler = null;
	private GiKbSaxLoaderRuleType ruleTypeHandler = null;
	private GiKbSaxLoaderSecApp secAppHandler = null;
	private GiKbSaxLoaderSecDevice secDeviceHandler = null;
	private GiKbSaxLoaderSecForm secFormHandler = null;
	private GiKbSaxLoaderSecGroup secGroupHandler = null;
	private GiKbSaxLoaderSecGroupForm secGroupFormHandler = null;
	private GiKbSaxLoaderSecGrpInc secGrpIncHandler = null;
	private GiKbSaxLoaderSecGrpMemb secGrpMembHandler = null;
	private GiKbSaxLoaderSecSession secSessionHandler = null;
	private GiKbSaxLoaderSecUser secUserHandler = null;
	private GiKbSaxLoaderSysCluster sysClusterHandler = null;
	private GiKbSaxLoaderTSecGroup tSecGroupHandler = null;
	private GiKbSaxLoaderTSecGrpInc tSecGrpIncHandler = null;
	private GiKbSaxLoaderTSecGrpMemb tSecGrpMembHandler = null;
	private GiKbSaxLoaderTenant tenantHandler = null;
	private GiKbSaxLoaderTool toolHandler = null;
	private GiKbSaxLoaderToolSet toolSetHandler = null;
	private GiKbSaxRootHandler saxRootHandler = null;

	private GiKbSaxDocHandler saxDocHandler = null;

	// Schema object accessors

	// SchemaObj accessors

	public IGiKbSchemaObj getSchemaObj() {
		return( schemaObj );
	}

	public void setSchemaObj( IGiKbSchemaObj value ) {
		schemaObj = value;
	}

	// Element Handler Resolver Factories

	protected GiKbSaxLoaderCluster getClusterHandler() {
		if( clusterHandler == null ) {
			clusterHandler = new GiKbSaxLoaderCluster( this );
			clusterHandler.addElementHandler( "HostNode", getHostNodeHandler() );
			clusterHandler.addElementHandler( "Tenant", getTenantHandler() );
			clusterHandler.addElementHandler( "SecApp", getSecAppHandler() );
			clusterHandler.addElementHandler( "SecGroup", getSecGroupHandler() );
			clusterHandler.addElementHandler( "SysCluster", getSysClusterHandler() );
		}
		return( clusterHandler );
	}
	protected GiKbSaxLoaderDefClass getDefClassHandler() {
		if( defClassHandler == null ) {
			defClassHandler = new GiKbSaxLoaderDefClass( this );
		}
		return( defClassHandler );
	}
	protected GiKbSaxLoaderGelBoilerplate getGelBoilerplateHandler() {
		if( gelBoilerplateHandler == null ) {
			gelBoilerplateHandler = new GiKbSaxLoaderGelBoilerplate( this );
		}
		return( gelBoilerplateHandler );
	}
	protected GiKbSaxLoaderGelBuiltin getGelBuiltinHandler() {
		if( gelBuiltinHandler == null ) {
			gelBuiltinHandler = new GiKbSaxLoaderGelBuiltin( this );
		}
		return( gelBuiltinHandler );
	}
	protected GiKbSaxLoaderGelCache getGelCacheHandler() {
		if( gelCacheHandler == null ) {
			gelCacheHandler = new GiKbSaxLoaderGelCache( this );
		}
		return( gelCacheHandler );
	}
	protected GiKbSaxLoaderGelCall getGelCallHandler() {
		if( gelCallHandler == null ) {
			gelCallHandler = new GiKbSaxLoaderGelCall( this );
		}
		return( gelCallHandler );
	}
	protected GiKbSaxLoaderGelConstrain getGelConstrainHandler() {
		if( gelConstrainHandler == null ) {
			gelConstrainHandler = new GiKbSaxLoaderGelConstrain( this );
		}
		return( gelConstrainHandler );
	}
	protected GiKbSaxLoaderGelCounter getGelCounterHandler() {
		if( gelCounterHandler == null ) {
			gelCounterHandler = new GiKbSaxLoaderGelCounter( this );
		}
		return( gelCounterHandler );
	}
	protected GiKbSaxLoaderGelError getGelErrorHandler() {
		if( gelErrorHandler == null ) {
			gelErrorHandler = new GiKbSaxLoaderGelError( this );
		}
		return( gelErrorHandler );
	}
	protected GiKbSaxLoaderGelExecutable getGelExecutableHandler() {
		if( gelExecutableHandler == null ) {
			gelExecutableHandler = new GiKbSaxLoaderGelExecutable( this );
		}
		return( gelExecutableHandler );
	}
	protected GiKbSaxLoaderGelExpansion getGelExpansionHandler() {
		if( gelExpansionHandler == null ) {
			gelExpansionHandler = new GiKbSaxLoaderGelExpansion( this );
		}
		return( gelExpansionHandler );
	}
	protected GiKbSaxLoaderGelInstruction getGelInstructionHandler() {
		if( gelInstructionHandler == null ) {
			gelInstructionHandler = new GiKbSaxLoaderGelInstruction( this );
		}
		return( gelInstructionHandler );
	}
	protected GiKbSaxLoaderGelIterator getGelIteratorHandler() {
		if( gelIteratorHandler == null ) {
			gelIteratorHandler = new GiKbSaxLoaderGelIterator( this );
		}
		return( gelIteratorHandler );
	}
	protected GiKbSaxLoaderGelModifier getGelModifierHandler() {
		if( gelModifierHandler == null ) {
			gelModifierHandler = new GiKbSaxLoaderGelModifier( this );
		}
		return( gelModifierHandler );
	}
	protected GiKbSaxLoaderGelPop getGelPopHandler() {
		if( gelPopHandler == null ) {
			gelPopHandler = new GiKbSaxLoaderGelPop( this );
		}
		return( gelPopHandler );
	}
	protected GiKbSaxLoaderGelPrefixLine getGelPrefixLineHandler() {
		if( gelPrefixLineHandler == null ) {
			gelPrefixLineHandler = new GiKbSaxLoaderGelPrefixLine( this );
		}
		return( gelPrefixLineHandler );
	}
	protected GiKbSaxLoaderGelReference getGelReferenceHandler() {
		if( gelReferenceHandler == null ) {
			gelReferenceHandler = new GiKbSaxLoaderGelReference( this );
		}
		return( gelReferenceHandler );
	}
	protected GiKbSaxLoaderGelSequence getGelSequenceHandler() {
		if( gelSequenceHandler == null ) {
			gelSequenceHandler = new GiKbSaxLoaderGelSequence( this );
		}
		return( gelSequenceHandler );
	}
	protected GiKbSaxLoaderGelSpread getGelSpreadHandler() {
		if( gelSpreadHandler == null ) {
			gelSpreadHandler = new GiKbSaxLoaderGelSpread( this );
		}
		return( gelSpreadHandler );
	}
	protected GiKbSaxLoaderGelSwitch getGelSwitchHandler() {
		if( gelSwitchHandler == null ) {
			gelSwitchHandler = new GiKbSaxLoaderGelSwitch( this );
		}
		return( gelSwitchHandler );
	}
	protected GiKbSaxLoaderGelSwitchLimb getGelSwitchLimbHandler() {
		if( gelSwitchLimbHandler == null ) {
			gelSwitchLimbHandler = new GiKbSaxLoaderGelSwitchLimb( this );
		}
		return( gelSwitchLimbHandler );
	}
	protected GiKbSaxLoaderGenBind getGenBindHandler() {
		if( genBindHandler == null ) {
			genBindHandler = new GiKbSaxLoaderGenBind( this );
		}
		return( genBindHandler );
	}
	protected GiKbSaxLoaderGenFile getGenFileHandler() {
		if( genFileHandler == null ) {
			genFileHandler = new GiKbSaxLoaderGenFile( this );
		}
		return( genFileHandler );
	}
	protected GiKbSaxLoaderGenItem getGenItemHandler() {
		if( genItemHandler == null ) {
			genItemHandler = new GiKbSaxLoaderGenItem( this );
		}
		return( genItemHandler );
	}
	protected GiKbSaxLoaderGenIterator getGenIteratorHandler() {
		if( genIteratorHandler == null ) {
			genIteratorHandler = new GiKbSaxLoaderGenIterator( this );
		}
		return( genIteratorHandler );
	}
	protected GiKbSaxLoaderGenReference getGenReferenceHandler() {
		if( genReferenceHandler == null ) {
			genReferenceHandler = new GiKbSaxLoaderGenReference( this );
		}
		return( genReferenceHandler );
	}
	protected GiKbSaxLoaderGenRule getGenRuleHandler() {
		if( genRuleHandler == null ) {
			genRuleHandler = new GiKbSaxLoaderGenRule( this );
		}
		return( genRuleHandler );
	}
	protected GiKbSaxLoaderGenTrunc getGenTruncHandler() {
		if( genTruncHandler == null ) {
			genTruncHandler = new GiKbSaxLoaderGenTrunc( this );
		}
		return( genTruncHandler );
	}
	protected GiKbSaxLoaderHostNode getHostNodeHandler() {
		if( hostNodeHandler == null ) {
			hostNodeHandler = new GiKbSaxLoaderHostNode( this );
		}
		return( hostNodeHandler );
	}
	protected GiKbSaxLoaderRuleCart getRuleCartHandler() {
		if( ruleCartHandler == null ) {
			ruleCartHandler = new GiKbSaxLoaderRuleCart( this );
			ruleCartHandler.addElementHandler( "GenItem", getGenItemHandler() );
			ruleCartHandler.addElementHandler( "GenIterator", getGenIteratorHandler() );
			ruleCartHandler.addElementHandler( "GenReference", getGenReferenceHandler() );
			ruleCartHandler.addElementHandler( "GenRule", getGenRuleHandler() );
			ruleCartHandler.addElementHandler( "GenTrunc", getGenTruncHandler() );
			ruleCartHandler.addElementHandler( "GenFile", getGenFileHandler() );
			ruleCartHandler.addElementHandler( "GenBind", getGenBindHandler() );
		}
		return( ruleCartHandler );
	}
	protected GiKbSaxLoaderRuleType getRuleTypeHandler() {
		if( ruleTypeHandler == null ) {
			ruleTypeHandler = new GiKbSaxLoaderRuleType( this );
		}
		return( ruleTypeHandler );
	}
	protected GiKbSaxLoaderSecApp getSecAppHandler() {
		if( secAppHandler == null ) {
			secAppHandler = new GiKbSaxLoaderSecApp( this );
			secAppHandler.addElementHandler( "SecForm", getSecFormHandler() );
		}
		return( secAppHandler );
	}
	protected GiKbSaxLoaderSecDevice getSecDeviceHandler() {
		if( secDeviceHandler == null ) {
			secDeviceHandler = new GiKbSaxLoaderSecDevice( this );
		}
		return( secDeviceHandler );
	}
	protected GiKbSaxLoaderSecForm getSecFormHandler() {
		if( secFormHandler == null ) {
			secFormHandler = new GiKbSaxLoaderSecForm( this );
		}
		return( secFormHandler );
	}
	protected GiKbSaxLoaderSecGroup getSecGroupHandler() {
		if( secGroupHandler == null ) {
			secGroupHandler = new GiKbSaxLoaderSecGroup( this );
			secGroupHandler.addElementHandler( "SecGrpInc", getSecGrpIncHandler() );
			secGroupHandler.addElementHandler( "SecGrpMemb", getSecGrpMembHandler() );
			secGroupHandler.addElementHandler( "SecGroupForm", getSecGroupFormHandler() );
		}
		return( secGroupHandler );
	}
	protected GiKbSaxLoaderSecGroupForm getSecGroupFormHandler() {
		if( secGroupFormHandler == null ) {
			secGroupFormHandler = new GiKbSaxLoaderSecGroupForm( this );
		}
		return( secGroupFormHandler );
	}
	protected GiKbSaxLoaderSecGrpInc getSecGrpIncHandler() {
		if( secGrpIncHandler == null ) {
			secGrpIncHandler = new GiKbSaxLoaderSecGrpInc( this );
		}
		return( secGrpIncHandler );
	}
	protected GiKbSaxLoaderSecGrpMemb getSecGrpMembHandler() {
		if( secGrpMembHandler == null ) {
			secGrpMembHandler = new GiKbSaxLoaderSecGrpMemb( this );
		}
		return( secGrpMembHandler );
	}
	protected GiKbSaxLoaderSecSession getSecSessionHandler() {
		if( secSessionHandler == null ) {
			secSessionHandler = new GiKbSaxLoaderSecSession( this );
		}
		return( secSessionHandler );
	}
	protected GiKbSaxLoaderSecUser getSecUserHandler() {
		if( secUserHandler == null ) {
			secUserHandler = new GiKbSaxLoaderSecUser( this );
			secUserHandler.addElementHandler( "SecDevice", getSecDeviceHandler() );
			secUserHandler.addElementHandler( "SecSession", getSecSessionHandler() );
		}
		return( secUserHandler );
	}
	protected GiKbSaxLoaderSysCluster getSysClusterHandler() {
		if( sysClusterHandler == null ) {
			sysClusterHandler = new GiKbSaxLoaderSysCluster( this );
		}
		return( sysClusterHandler );
	}
	protected GiKbSaxLoaderTSecGroup getTSecGroupHandler() {
		if( tSecGroupHandler == null ) {
			tSecGroupHandler = new GiKbSaxLoaderTSecGroup( this );
			tSecGroupHandler.addElementHandler( "TSecGrpInc", getTSecGrpIncHandler() );
			tSecGroupHandler.addElementHandler( "TSecGrpMemb", getTSecGrpMembHandler() );
		}
		return( tSecGroupHandler );
	}
	protected GiKbSaxLoaderTSecGrpInc getTSecGrpIncHandler() {
		if( tSecGrpIncHandler == null ) {
			tSecGrpIncHandler = new GiKbSaxLoaderTSecGrpInc( this );
		}
		return( tSecGrpIncHandler );
	}
	protected GiKbSaxLoaderTSecGrpMemb getTSecGrpMembHandler() {
		if( tSecGrpMembHandler == null ) {
			tSecGrpMembHandler = new GiKbSaxLoaderTSecGrpMemb( this );
		}
		return( tSecGrpMembHandler );
	}
	protected GiKbSaxLoaderTenant getTenantHandler() {
		if( tenantHandler == null ) {
			tenantHandler = new GiKbSaxLoaderTenant( this );
			tenantHandler.addElementHandler( "TSecGroup", getTSecGroupHandler() );
			tenantHandler.addElementHandler( "RuleCart", getRuleCartHandler() );
		}
		return( tenantHandler );
	}
	protected GiKbSaxLoaderTool getToolHandler() {
		if( toolHandler == null ) {
			toolHandler = new GiKbSaxLoaderTool( this );
		}
		return( toolHandler );
	}
	protected GiKbSaxLoaderToolSet getToolSetHandler() {
		if( toolSetHandler == null ) {
			toolSetHandler = new GiKbSaxLoaderToolSet( this );
		}
		return( toolSetHandler );
	}
	// Root Element Handler Resolver Factory

	protected GiKbSaxRootHandler getSaxRootHandler() {
		if( saxRootHandler == null ) {
			saxRootHandler = new GiKbSaxRootHandler( this );
			saxRootHandler.addElementHandler( "GiKb", getSaxDocHandler() );
		}
		return( saxRootHandler );
	}

	// Root Element Handler

	/*
	 *	GiKbSaxRootHandler XML SAX Root Element Handler implementation
	 */
	public class GiKbSaxRootHandler
		extends CFLibXmlCoreElementHandler
	{
		public GiKbSaxRootHandler( GiKbSaxLoader saxLoader ) {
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

	protected GiKbSaxDocHandler getSaxDocHandler() {
		if( saxDocHandler == null ) {
			saxDocHandler = new GiKbSaxDocHandler( this );
			saxDocHandler.addElementHandler( "Cluster", getClusterHandler() );
			saxDocHandler.addElementHandler( "DefClass", getDefClassHandler() );
			saxDocHandler.addElementHandler( "GelCache", getGelCacheHandler() );
			saxDocHandler.addElementHandler( "GelSwitchLimb", getGelSwitchLimbHandler() );
			saxDocHandler.addElementHandler( "RuleType", getRuleTypeHandler() );
			saxDocHandler.addElementHandler( "SecUser", getSecUserHandler() );
			saxDocHandler.addElementHandler( "Tool", getToolHandler() );
			saxDocHandler.addElementHandler( "ToolSet", getToolSetHandler() );
		}
		return( saxDocHandler );
	}

	// Document Element Handler

	/*
	 *	GiKbSaxDocHandler XML SAX Doc Element Handler implementation
	 */
	public class GiKbSaxDocHandler
		extends CFLibXmlCoreElementHandler
	{
		public GiKbSaxDocHandler( GiKbSaxLoader saxLoader ) {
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

	public LoaderBehaviourEnum getDefClassLoaderBehaviour() {
		return( defClassLoaderBehaviour );
	}

	public void setDefClassLoaderBehaviour( LoaderBehaviourEnum value ) {
		defClassLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelBoilerplateLoaderBehaviour() {
		return( gelBoilerplateLoaderBehaviour );
	}

	public void setGelBoilerplateLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelBoilerplateLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelBuiltinLoaderBehaviour() {
		return( gelBuiltinLoaderBehaviour );
	}

	public void setGelBuiltinLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelBuiltinLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelCacheLoaderBehaviour() {
		return( gelCacheLoaderBehaviour );
	}

	public void setGelCacheLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelCacheLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelCallLoaderBehaviour() {
		return( gelCallLoaderBehaviour );
	}

	public void setGelCallLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelCallLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelConstrainLoaderBehaviour() {
		return( gelConstrainLoaderBehaviour );
	}

	public void setGelConstrainLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelConstrainLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelCounterLoaderBehaviour() {
		return( gelCounterLoaderBehaviour );
	}

	public void setGelCounterLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelCounterLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelErrorLoaderBehaviour() {
		return( gelErrorLoaderBehaviour );
	}

	public void setGelErrorLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelErrorLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelExecutableLoaderBehaviour() {
		return( gelExecutableLoaderBehaviour );
	}

	public void setGelExecutableLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelExecutableLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelExpansionLoaderBehaviour() {
		return( gelExpansionLoaderBehaviour );
	}

	public void setGelExpansionLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelExpansionLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelInstructionLoaderBehaviour() {
		return( gelInstructionLoaderBehaviour );
	}

	public void setGelInstructionLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelInstructionLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelIteratorLoaderBehaviour() {
		return( gelIteratorLoaderBehaviour );
	}

	public void setGelIteratorLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelIteratorLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelModifierLoaderBehaviour() {
		return( gelModifierLoaderBehaviour );
	}

	public void setGelModifierLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelModifierLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelPopLoaderBehaviour() {
		return( gelPopLoaderBehaviour );
	}

	public void setGelPopLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelPopLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelPrefixLineLoaderBehaviour() {
		return( gelPrefixLineLoaderBehaviour );
	}

	public void setGelPrefixLineLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelPrefixLineLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelReferenceLoaderBehaviour() {
		return( gelReferenceLoaderBehaviour );
	}

	public void setGelReferenceLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelReferenceLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelSequenceLoaderBehaviour() {
		return( gelSequenceLoaderBehaviour );
	}

	public void setGelSequenceLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelSequenceLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelSpreadLoaderBehaviour() {
		return( gelSpreadLoaderBehaviour );
	}

	public void setGelSpreadLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelSpreadLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelSwitchLoaderBehaviour() {
		return( gelSwitchLoaderBehaviour );
	}

	public void setGelSwitchLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelSwitchLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGelSwitchLimbLoaderBehaviour() {
		return( gelSwitchLimbLoaderBehaviour );
	}

	public void setGelSwitchLimbLoaderBehaviour( LoaderBehaviourEnum value ) {
		gelSwitchLimbLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGenBindLoaderBehaviour() {
		return( genBindLoaderBehaviour );
	}

	public void setGenBindLoaderBehaviour( LoaderBehaviourEnum value ) {
		genBindLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGenFileLoaderBehaviour() {
		return( genFileLoaderBehaviour );
	}

	public void setGenFileLoaderBehaviour( LoaderBehaviourEnum value ) {
		genFileLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGenItemLoaderBehaviour() {
		return( genItemLoaderBehaviour );
	}

	public void setGenItemLoaderBehaviour( LoaderBehaviourEnum value ) {
		genItemLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGenIteratorLoaderBehaviour() {
		return( genIteratorLoaderBehaviour );
	}

	public void setGenIteratorLoaderBehaviour( LoaderBehaviourEnum value ) {
		genIteratorLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGenReferenceLoaderBehaviour() {
		return( genReferenceLoaderBehaviour );
	}

	public void setGenReferenceLoaderBehaviour( LoaderBehaviourEnum value ) {
		genReferenceLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGenRuleLoaderBehaviour() {
		return( genRuleLoaderBehaviour );
	}

	public void setGenRuleLoaderBehaviour( LoaderBehaviourEnum value ) {
		genRuleLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getGenTruncLoaderBehaviour() {
		return( genTruncLoaderBehaviour );
	}

	public void setGenTruncLoaderBehaviour( LoaderBehaviourEnum value ) {
		genTruncLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getHostNodeLoaderBehaviour() {
		return( hostNodeLoaderBehaviour );
	}

	public void setHostNodeLoaderBehaviour( LoaderBehaviourEnum value ) {
		hostNodeLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getRuleCartLoaderBehaviour() {
		return( ruleCartLoaderBehaviour );
	}

	public void setRuleCartLoaderBehaviour( LoaderBehaviourEnum value ) {
		ruleCartLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getRuleTypeLoaderBehaviour() {
		return( ruleTypeLoaderBehaviour );
	}

	public void setRuleTypeLoaderBehaviour( LoaderBehaviourEnum value ) {
		ruleTypeLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecAppLoaderBehaviour() {
		return( secAppLoaderBehaviour );
	}

	public void setSecAppLoaderBehaviour( LoaderBehaviourEnum value ) {
		secAppLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecDeviceLoaderBehaviour() {
		return( secDeviceLoaderBehaviour );
	}

	public void setSecDeviceLoaderBehaviour( LoaderBehaviourEnum value ) {
		secDeviceLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecFormLoaderBehaviour() {
		return( secFormLoaderBehaviour );
	}

	public void setSecFormLoaderBehaviour( LoaderBehaviourEnum value ) {
		secFormLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecGroupLoaderBehaviour() {
		return( secGroupLoaderBehaviour );
	}

	public void setSecGroupLoaderBehaviour( LoaderBehaviourEnum value ) {
		secGroupLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecGroupFormLoaderBehaviour() {
		return( secGroupFormLoaderBehaviour );
	}

	public void setSecGroupFormLoaderBehaviour( LoaderBehaviourEnum value ) {
		secGroupFormLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecGrpIncLoaderBehaviour() {
		return( secGrpIncLoaderBehaviour );
	}

	public void setSecGrpIncLoaderBehaviour( LoaderBehaviourEnum value ) {
		secGrpIncLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecGrpMembLoaderBehaviour() {
		return( secGrpMembLoaderBehaviour );
	}

	public void setSecGrpMembLoaderBehaviour( LoaderBehaviourEnum value ) {
		secGrpMembLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecSessionLoaderBehaviour() {
		return( secSessionLoaderBehaviour );
	}

	public void setSecSessionLoaderBehaviour( LoaderBehaviourEnum value ) {
		secSessionLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSecUserLoaderBehaviour() {
		return( secUserLoaderBehaviour );
	}

	public void setSecUserLoaderBehaviour( LoaderBehaviourEnum value ) {
		secUserLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getSysClusterLoaderBehaviour() {
		return( sysClusterLoaderBehaviour );
	}

	public void setSysClusterLoaderBehaviour( LoaderBehaviourEnum value ) {
		sysClusterLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getTSecGroupLoaderBehaviour() {
		return( tSecGroupLoaderBehaviour );
	}

	public void setTSecGroupLoaderBehaviour( LoaderBehaviourEnum value ) {
		tSecGroupLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getTSecGrpIncLoaderBehaviour() {
		return( tSecGrpIncLoaderBehaviour );
	}

	public void setTSecGrpIncLoaderBehaviour( LoaderBehaviourEnum value ) {
		tSecGrpIncLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getTSecGrpMembLoaderBehaviour() {
		return( tSecGrpMembLoaderBehaviour );
	}

	public void setTSecGrpMembLoaderBehaviour( LoaderBehaviourEnum value ) {
		tSecGrpMembLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getTenantLoaderBehaviour() {
		return( tenantLoaderBehaviour );
	}

	public void setTenantLoaderBehaviour( LoaderBehaviourEnum value ) {
		tenantLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getToolLoaderBehaviour() {
		return( toolLoaderBehaviour );
	}

	public void setToolLoaderBehaviour( LoaderBehaviourEnum value ) {
		toolLoaderBehaviour = value;
	}

	public LoaderBehaviourEnum getToolSetLoaderBehaviour() {
		return( toolSetLoaderBehaviour );
	}

	public void setToolSetLoaderBehaviour( LoaderBehaviourEnum value ) {
		toolSetLoaderBehaviour = value;
	}

	// Parse a file

	public void parseFile( String url ) {
		parse( url );
	}
}
