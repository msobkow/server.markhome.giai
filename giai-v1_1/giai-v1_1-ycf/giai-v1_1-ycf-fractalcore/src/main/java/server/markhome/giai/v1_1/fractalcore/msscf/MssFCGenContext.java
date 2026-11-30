/*
 *	server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation Yorkton Code Fractal 1.1.42
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI Yorkton Code Fractal 1.1.42 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
 *	pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
 *	licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.  Once this version
 *	successfully runs the knowledge base and models for the GiAI 1.1 systems, Alpha 21 will be released based on this variant of the code, and the code under
 *	The github repository git://github.com/msobkow/server.markhome.giai.giaiycf will be decommissioned and no longer included in the line and source counts for
 *	the project.
 *
 *	The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-v1_1-ycf-core Service interfaces and implementations; they are
 *	Licensed under the GNU Librery General Public License, Version 3.0 or later, or under a Commercial License purchased from Mark Stephen Sobkow by contacting
 *	him at mark.sobkow@gmai.com negotiating terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
 *	legal currency transfer facilities, and receive your customized Commercial License granting permission to extend and enhance the GNU Library GPL 3.0 or
 *	later and GNU GPL 3.0 or later licensed code base.
 *
 *	Most other GiAI code is licensed under the GNU General Public License, Version 3.0 or later, or under a Commercial License purchesed from Mark Sobkow
 *	as described above, with the sole exception of the GiAISecure and GiAIInterNet Schema Definitions and their fractal and hand-written implementations,
 *	which are Licensed under the Apache 2.0 License, as they are used to form the foundations for code used to secure end development applications and systems
 *	according to national and local security considerations, and to access the InterNet according to any security restrictions required by the duly elected
 *	government of the nation in question and the implementation of the security considerations.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application
 *	source code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or
 *	if you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian
 *	Application Source Code Development, Deployment, and Distribution.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *
 *	You may obtain a copy of the Open Source Licenses supported at:
 *
    http://gnu.org/
    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen
 *	Sobkow for a commercial license at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: Apache-2.0-or-later
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.msscf;

import java.io.*;
import java.util.*;
import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;

public class MssCFGenContext
extends CFGenKbGenItemEditObj
{
	protected MssCFEngine				genEngine;

	/**
	 *	Generation contexts form a simple stack.
	 */
	protected MssCFGenContext			prevContext = null;

	/**
	 *	The generation context needs to track information about the file being
	 *	generated.
	 */
	protected String					generatingBuild = "1";
	protected String					rootGenDir = null;
	protected String					outputDirName = null;
	protected String					outputGenerateOnce = null;
	protected String					outputModuleName = null;
	protected String					outputBaseName = null;
	protected String					outputName = null;
	protected String					outputFullName = null;
	protected PrintStream				output = null;
	protected MssCFGenFileObj			genFile = null;
	protected MssCFGenContext			genFileContext = null;
	protected String					genGenerateOnce = null;
	protected String					genModuleName = null;
	protected String					genBasePackageName = null;
	protected String					genSubPackageName = null;
	protected String					genDefClassName = null;
	protected String					sourceBundle = null;
	protected String					sourcePackage = null;

	/**
	 *	The generation context also tracks the current generation definition,
	 *	scope definition, and classes of them.
	 */
	protected ICFLibAnyObj			genDef = null;
	protected ICFLibAnyObj			scopeDef = null;

	/**
	 *	In order to support positional/indexed parameter binding, counters are
	 *	provided that can be created and used within a context.  They're automatically
	 *	disposed when the context stack pops.
	 */
	protected Map<String,MssCFCounter> counterMap;

	public String getGeneratingBuild() {
		return( generatingBuild );
	}

	public void setGeneratingBuild( String buildString ) {
		if( ( buildString == null ) || ( buildString.length() <= 0 ) ) {
			throw new CFLibNullArgumentException( getClass(),
				"setGeneratingBuild",
				1,
				"buildString" );
		}
		if( buildString != generatingBuild ) {
			generatingBuild = buildString;
		}
	}

	public String getSourceBundle() {
		return( sourceBundle );
	}

	public ICFLibAnyObj getGenDef() {
		return (genDef);
	}

	public void setGenDef( ICFLibAnyObj value ) {
		final String S_ProcName = "setGenDef";
		genDef = value;
		if( genDef != null ) {
			String genDefClassName = genDef.getGenDefName();
			if( genDefClassName == null ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					"genDef.getGenDefName() returned null" );
			}
			ICFGenKbDefClassObj optionalLookupGenDef = getSchema().getDefClassTableObj().readDefClassByNameIdx( genDefClassName );
			if( optionalLookupGenDef == null ) {
				throw new CFLibNullArgumentException( getClass(),
					S_ProcName,
					"Could not resolve optionalLookupGenDef for \"" + genDefClassName + "\"" );
			}
			setRequiredLookupGenDef( optionalLookupGenDef );
			if( optionalLookupGenDef != getRequiredLookupGenDef() ) {
				throw new CFLibRuntimeException( getClass(),
					S_ProcName,
					"getRequiredLookupGenDef() is out of sync with what we just set!" );
			}
		}
	}

	public ICFLibAnyObj getScopeDef() {
		return (scopeDef);
	}

	public MssCFEngine getGenEngine() {
		return( genEngine );
	}

	public void setGenEngine( MssCFEngine value ) {
		genEngine = value;
	}

	public MssCFGenContext getGenFileContext() {
		return( genFileContext );
	}

	public String getGenFileGenerateOnce() {
		return( outputGenerateOnce );
	}

	public String getGenFileModuleName() {
		return( outputModuleName );
	}

	public String getGenFileBaseName() {
		return( outputBaseName );
	}

	public String getGenFileName() {
		return( outputName );
	}

	public String getGenFileFullName() {
		return( outputFullName );
	}

	public String getSourcePackage() {
		return( sourceBundle );
	}

	public String getGeneratorName() {
		String retval = genEngine.getGeneratorName();
		return( retval );
	}

	public String getGeneratorVersion() {
		String retval = genEngine.getGeneratorVersion();
		return( retval );
	}

	public String getGenDate() {
		String retval = genEngine.getGenTimestampString();
		return( retval );
	}

	public String getGenTime() {
		String retval = null; // genEngine.getGenTimeString();
		return( retval );
	}

	public String getGenTimestamp() {
		String retval = genEngine.getGenTimestampString();
		return( retval );
	}

	public String getGenSerializableUID() {
		String retval = genEngine.getNextGenSerializableUIDString();
		return( retval );
	}

	protected ICFGenKbGelInstructionObj genBasePackageBin = null;

	public String getGenBasePackageName() {
		if (genBasePackageName == null) {
			if( genBasePackageBin == null ) {
				if (genFile != null) {
					StringBuffer execName = new StringBuffer( genFile.getGenDefName() );
					execName.append( "::" );
					if( genFile.getOptionalLookupScopeDef() != null ) {
						execName.append( genFile.getOptionalLookupScopeDef().getRequiredName() );
						execName.append( "::" );
					}
					else {
						execName.append( "Object::" );
					}
					execName.append( genFile.getRequiredLookupGenDef().getRequiredName() );
					execName.append( ".BasePackageName" );
					String src = genFile.getOptionalBasePackageName();
					genBasePackageBin = genEngine.getGelCompiler().compileExecutable( execName.toString(), src, genFile );
				}
			}
			if( genBasePackageBin != null ) {
				genBasePackageName = genBasePackageBin.expand( this );
			}
		}
		return (genBasePackageName);
	}

	protected String getGenGenerateOnce() {
		if( genFile != null ) {
			genGenerateOnce = genFile.getOptionalGenerateOnce();
		}
		return( genGenerateOnce );
	}

	protected ICFGenKbGelInstructionObj genModuleNameBin = null;

	public String getGenModuleName() {
		if (genModuleName == null) {
			if( genModuleNameBin == null ) {
				if (genFile != null) {
					StringBuffer execName = new StringBuffer( genFile.getGenDefName() );
					execName.append( "::" );
					if( genFile.getOptionalLookupScopeDef() != null ) {
						execName.append( genFile.getOptionalLookupScopeDef().getRequiredName() );
						execName.append( "::" );
					}
					else {
						execName.append( "Object::" );
					}
					execName.append( genFile.getRequiredLookupGenDef().getRequiredName() );
					execName.append( ".ModuleName" );
					String src = genFile.getOptionalModuleName();
					genModuleNameBin = genEngine.getGelCompiler().compileExecutable( execName.toString(), src, genFile );
				}
			}
			if( genModuleNameBin != null ) {
				genModuleName = genModuleNameBin.expand( this );
			}
		}
		return (genModuleName);
	}

	public MssCFGenFileObj getGenFile() {
		return (genFile);
	}

	public String getGenSubPackageName() {
		if (genSubPackageName == null) {
			if (genFile != null) {
				genSubPackageName = genFile.getSubPackage( this );
			}
		}
		return (genSubPackageName);
	}

	public MssCFGenContext getPrevContext() {
		return (prevContext);
	}

	public String getRootGenDir() {
		return (rootGenDir);
	}

	/**
	 *	Construct an expansion context for the stack that pushes a sub class and definition.
	 */
	public MssCFGenContext(
		String				buildString,
		MssCFGenContext		genContext,
		String				subClassGenDefName,
		ICFLibAnyObj		subObject )
	{
		super( new CFGenKbGenItemObj( genContext.getGenEngine().getCFGenKbSchema() ) );
		final String S_ProcName = "MssCFGenContext.MssCFGenContext(3 args): ";

		genEngine = genContext.getGenEngine();
		setGeneratingBuild( buildString );
		setRequiredLookupToolSet( genContext.getRequiredLookupToolSet() );
		setRequiredName( genContext.getRequiredName() );

		setRequiredLookupGenDef( genEngine.getCFGenKbSchema().getDefClassTableObj().readDefClassByNameIdx(subClassGenDefName) );
		if (getRequiredLookupGenDef() == null ) {
			throw new RuntimeException(S_ProcName + "Could not resolve RequiredLookupGenDef name " + subClassGenDefName);
		}
		rootGenDir = genContext.rootGenDir;
		prevContext = genContext;

		output = genContext.output;
		outputDirName = genContext.outputDirName;
		outputGenerateOnce = genContext.outputGenerateOnce;
		outputModuleName = genContext.outputModuleName;
		outputBaseName = genContext.outputBaseName;
		outputName = genContext.outputName;
		outputFullName = genContext.outputFullName;
		genFile = genContext.genFile;
		if( genFile != null ) {
			outputGenerateOnce = genFile.getOptionalGenerateOnce();
		}
		genFileContext = genContext.genFileContext;
		genDefClassName = getRequiredLookupGenDef().getRequiredName();
		genGenerateOnce = genContext.genGenerateOnce;
		genModuleName = genContext.genModuleName;
		genBasePackageName = genContext.genBasePackageName;
		genSubPackageName = genContext.genSubPackageName;
		sourceBundle = genContext.sourceBundle;
		sourcePackage = genContext.sourcePackage;

		counterMap = new HashMap<String,MssCFCounter>();

		scopeDef = genContext.getGenDef();
		genDef = subObject;
	}



	/**
	 *	Construct an instance.  Only invoked to create binding entries.
	 */
	public MssCFGenContext(
		String				generatingBuild,
		MssCFEngine			engine,
		String				argRootGenDir,
		String				toolset,
		String				scopeDefClassName,
		String				genDefClassName,
		String				itemName )
	{
		super(new CFGenKbGenItemObj(engine.getCFGenKbSchema()));

		final String S_ProcName = "MssCFGenContext.MssCFGenContext(5 args) ";

		setGeneratingBuild( generatingBuild );

		setGenEngine( engine );

		setRequiredLookupToolSet( genEngine.getCFGenKbSchema().getToolSetTableObj().readToolSetByNameIdx(toolset) );
		if( scopeDefClassName != null && scopeDefClassName.length() > 0 ) {
			setOptionalLookupScopeDef( genEngine.getCFGenKbSchema().getDefClassTableObj().readDefClassByNameIdx(scopeDefClassName) );
		}
		else {
			setOptionalLookupScopeDef( null );
		}
		setRequiredLookupGenDef( genEngine.getCFGenKbSchema().getDefClassTableObj().readDefClassByNameIdx(genDefClassName) );
		if (getRequiredLookupGenDef() == null) {
			throw new RuntimeException(S_ProcName + "RequiredLookupGenDef could not be resolved for name " + genDefClassName);
		}

		setRequiredName( itemName );

		rootGenDir = argRootGenDir;
		prevContext = null;

		output = null;
		outputDirName = null;
		outputGenerateOnce = null;
		outputModuleName = null;
		outputBaseName = null;
		outputName = null;
		outputFullName = null;

		genFile = null;
		genFileContext = null;
		genGenerateOnce = null;
		genModuleName = null;
		genBasePackageName = null;
		genSubPackageName = null;
		genDefClassName = null;

		counterMap = new HashMap<String,MssCFCounter>();

		sourceBundle = null;
		sourcePackage = null;

		genDef = null;
		scopeDef = null;
	}



	/**
	 *	Construct an expansion context for the stack.
	 */
	public MssCFGenContext(
		String				generatingBuild,
		MssCFEngine			engine,
		String				argRootGenDir,
		String				toolset,
		String				scopeDefClassName,
		String				genDefClassName,
		String				itemName,
		ICFLibAnyObj		argGenDef,
		ICFLibAnyObj		argScopeDef )
	{
		super(new CFGenKbGenItemObj(engine.getCFGenKbSchema()));

		final String S_ProcName = "MssCFGenContext.MssCFGenContext(7 args) ";

		setGeneratingBuild( generatingBuild );

		setGenEngine( engine );

		setRequiredLookupToolSet( genEngine.getCFGenKbSchema().getToolSetTableObj().readToolSetByNameIdx(toolset) );
		if( scopeDefClassName != null && scopeDefClassName.length() > 0 ) {
			setOptionalLookupScopeDef( genEngine.getCFGenKbSchema().getDefClassTableObj().readDefClassByNameIdx(scopeDefClassName) );
		}
		else {
			setOptionalLookupScopeDef( null );
		}
		setRequiredLookupGenDef( genEngine.getCFGenKbSchema().getDefClassTableObj().readDefClassByNameIdx(genDefClassName) );
		if (getRequiredLookupGenDef() == null) {
			throw new RuntimeException(S_ProcName + "RequiredLookupGenDef could not be resolved for name " + genDefClassName);
		}
		setRequiredName( itemName );

		rootGenDir = argRootGenDir;
		prevContext = null;

		output = null;
		outputDirName = null;
		outputGenerateOnce = null;
		outputModuleName = null;
		outputBaseName = null;
		outputName = null;
		outputFullName = null;

		genFile = null;
		genFileContext = null;
		genGenerateOnce = null;
		genModuleName = null;
		genBasePackageName = null;
		genSubPackageName = null;
		genDefClassName = null;

		counterMap = new HashMap<String,MssCFCounter>();

		sourceBundle = null;
		sourcePackage = null;

		genDefClassName = getRequiredLookupGenDef().getRequiredName();

		genDef = argGenDef;
		scopeDef = argScopeDef;
	}

	/**
	 *	Build a reference context
	 */
	public MssCFGenContext buildRefContext( String generatingBuild, ICFLibAnyObj genDef ) {
		MssCFGenContext		priorContext = null;
		ICFLibAnyObj		scopeDef = null;
		MssCFGenContext		ret = null;

		if( ( generatingBuild == null ) || ( generatingBuild.length() <= 0 ) ) {
			generatingBuild = getGeneratingBuild();
		}

	//	If we have more scope available, follow it first

		scopeDef = genDef.getObjScope();
		if( scopeDef != null ) {
			priorContext = buildRefContext( generatingBuild, scopeDef );
		}

	//	"Call" the current scope from the prior scope.  If we have no
	//	prior context, we have to treat the current artificial context
	//	as being the top.

		if( priorContext != null ) {
			ret = priorContext.getGenEngine().getGenContextFactory().newGenContext( generatingBuild,
				priorContext,
				genDef.getGenDefName(),
				genDef );
		}
		else {
			ret = getGenEngine().getGenContextFactory().newGenContext( generatingBuild,
				genEngine,
				rootGenDir,
				this.getRequiredLookupToolSet().getRequiredName(),
				null,
				genDef.getGenDefName(),
				genEngine.getTargetRuleName() );

			ret.rootGenDir = rootGenDir;
			ret.prevContext = this;

			ret.output = output;
			ret.outputDirName = outputDirName;
			ret.outputGenerateOnce = outputGenerateOnce;
			ret.outputModuleName = outputModuleName;
			ret.outputBaseName = outputBaseName;
			ret.outputName = outputName;
			ret.outputFullName = outputFullName;
			ret.genFile = genFile;
			if( ret.genFile != null ) {
				ret.outputGenerateOnce = ret.genFile.getOptionalGenerateOnce();
			}
			ret.genFileContext = genFileContext;
			ret.genSubPackageName = genSubPackageName;
			ret.genDefClassName = genDefClassName;
			ret.sourceBundle = sourceBundle;
			ret.sourcePackage = sourcePackage;
			ret.genDef = genDef;
		}

		return( ret );
	}

	public void setRootGenDir( String value ) {
		rootGenDir = value;
	}

	public void setPrevContext( MssCFGenContext value ) {
		prevContext = value;
	}

	public void setOutput( PrintStream value ) {
		output = value;
	}

	public void setOutputDirName( String value ) {
		outputDirName = value;
	}

	public void setOutputGenerateOnce( String value ) {
		outputGenerateOnce = value;
	}

	public void setOutputModuleName( String value ) {
		outputModuleName = value;
	}

	public void setOutputBaseName( String value ) {
		outputBaseName = value;
	}

	public void setOutputName( String value ) {
		outputName = value;
	}

	public void setOutputFullName( String value ) {
		outputFullName = value;
	}

	public void setGenFile( MssCFGenFileObj value ) {
		genFile = value;
		if( genFile != null ) {
			outputGenerateOnce = genFile.getOptionalGenerateOnce();
			outputModuleName = genFile.getModuleName( this );
		}
		else {
			outputGenerateOnce = null;
			outputModuleName = null;
		}
	}

	public void setGenFileContext( MssCFGenContext value ) {
		genFileContext = value;
	}

	public void setGenSubPackageName( String value ) {
		genSubPackageName = value;
	}

	public void setGenDefClassName( String value ) {
		genDefClassName = value;
	}

	public void setSourceBundle( String value ) {
		sourceBundle = value;
	}

	public void setSourcePackage( String value ) {
		sourcePackage = value;
	}

	/**
	 *	Close the source file
	 */
	public void closeSourceFile() {
		if( output != null ) {
			output.close();
		}

		output = null;
		outputDirName = null;
		outputGenerateOnce = null;
		outputModuleName = null;
		outputBaseName = null;
		outputName = null;
		outputFullName = null;

		genFile = null;
		genFileContext = null;
		genDefClassName = null;
		genSubPackageName = null;

		sourceBundle = null;
		sourcePackage = null;
	}


	/**
	 *	Expand the body of an item
	 */
	public String expandItemBody( ICFGenKbGenItemObj genItem )
	{
		String ret = null;
		final String S_ProcName = "MssCFGenContext.expandItemBody() ";

		if( this.getGenEngine().getDebugMode() ) {
			String tbe = genItem.getRequiredName();
			if( tbe != null ) {
				System.err.println( "Expanding " + tbe + "..." );
			}
			else {
				System.err.println( "Expanding ?null?..." );
			}
		}

		if( genItem instanceof MssCFGenFileObj ) {
			ret = ((MssCFGenFileObj)genItem).expandBody( this );
		}
		else if( genItem instanceof MssCFGenRuleObj ) {
   			ret = ((MssCFGenRuleObj)genItem).expandBody( this );
		}
		else if (genItem instanceof MssCFGenTruncObj)
		{
			ret = ((MssCFGenTruncObj)genItem).expandBody(this);
		}
		else if (genItem instanceof MssCFGenBindObj)
		{
			ret = ((MssCFGenBindObj)genItem).expandBody( this );
		}
		else if( genItem instanceof MssCFGenReferenceObj ) {
			throw new RuntimeException(S_ProcName + "Cannot expand reference " + genItem.getRequiredName() + " directly");
		}
		else if( genItem instanceof MssCFGenIteratorObj ) {
   			ret = ((MssCFGenIteratorObj)genItem).expandBody( this );
		}
		else {
			throw new RuntimeException( S_ProcName +  "Unsupported generation item class" );
		}

		return( ret );
	}

	public void flush()
	{
		output.flush();
	}

	public void newLine()
	{
		output.append("\n");
	}

	public void openSourceFile(
		MssCFGenFileObj			argGenFile,
		String					argGenDefClassName,
		String					argSourceBundle,
		String					moduleName,
		String					fullPackage,
		String					baseGenDir,
		String					baseWorkDir,
		String					srcFileDir,
		String					fileName,
		String					generateOnce )
	{
		FileOutputStream		fileWriter = null;
		FileOutputStream		outputFile = null;
		String					fileSep = null;
		String					sysDirName = null;

		final String S_ProcName = "MssCFGenContext.openSourceFile() ";

		if( argGenFile == null ) {
			throw new RuntimeException( S_ProcName + "argGenFile is null" );
		}

		if( ( argGenDefClassName == null ) || ( argGenDefClassName.length() == 0 ) ) {
			throw new RuntimeException( S_ProcName + "argGenDefClassName is null or empty" );
		}

		if( argSourceBundle == null ) {
			throw new RuntimeException( S_ProcName + "argSourceBundle is null or empty" );
		}

		if( moduleName == null ) {
			throw new RuntimeException( S_ProcName + "moduleName is null" );
		}

		if( fullPackage == null ) {
			throw new RuntimeException( S_ProcName + "fullPackage is null" );
		}

		if( ( baseGenDir == null ) || ( baseGenDir.length() == 0 ) ) {
			throw new RuntimeException( S_ProcName + "baseGenDir is null or empty" );
		}

//		if( ( baseWorkDir == null ) || ( baseWorkDir.length() == 0 ) ) {
//			throw new RuntimeException( S_ProcName + "baseWorkDir is null or empty" );
//		}

		if( ( fileName == null ) || ( fileName.length() == 0 ) ) {
			throw new RuntimeException( S_ProcName + "fileName is null or empty" );
		}

		if( output != null ) {
			throw new RuntimeException( S_ProcName + "Generation context is already writing \""
				+ outputName
				+ "\"" );
		}

		//	Save the generation context

		setGenFile( argGenFile );
		genFileContext = this;
		genDefClassName = argGenDefClassName; 
		int lastDot = fileName.lastIndexOf( '.' );
		if( lastDot >= 0 ) {
			outputDirName = fileName.substring( 0, lastDot );
		}
		else {
			outputDirName = fileName;
		}
		outputName = fileName;
		if (srcFileDir != null) {
			outputDirName = baseGenDir + File.separator + srcFileDir;
		}
		else {
			outputDirName = baseGenDir;
		}
		sourceBundle = argSourceBundle;
		sourcePackage = fullPackage;

		outputModuleName = moduleName;

		/*
		 *	Internally the code always uses forward slashes to separate file names,
		 *	so we need to switch them over to backslashes on DOS derived file systems
		 *	such as DOS, Win95, WinNT, and OS/2.
		 */
		String outputWorkName;
		fileSep = File.separator;
		if (fileSep.length() == 1) {
			outputWorkName = ( /* baseWorkDir + fileSep + */ srcFileDir + fileSep + outputName ).replace('/', fileSep.charAt(0));
			outputFullName = ( outputDirName + fileSep + outputName ).replace('/', fileSep.charAt(0));
			sysDirName = outputDirName.replace( '/', fileSep.charAt(0) );
		}
		else {
			outputWorkName = /* baseWorkDir + fileSep + */ srcFileDir + fileSep + outputName;
			outputFullName = outputDirName + fileSep + outputName;
			sysDirName = outputDirName;
		}

		createDirectory(sysDirName);

		final String S_Empty = "";
		final String S_False = "false";
		final String S_No = "no";
		final String S_True = "true";
		final String S_Yes = "yes";

		try {
			File file = new File( outputFullName );
			if( file.exists() ) {
				// Fully validate the value of generateOnce
				if( ( generateOnce == null )
				 	|| generateOnce.equals( S_Empty )
				 	|| generateOnce.equals( S_False )
				 	|| generateOnce.equals( S_No ) )
				{
					outputFile = new FileOutputStream(outputFullName, false);
				}
				else if( S_True.equals( generateOnce )
					|| S_Yes.equals( generateOnce ) )
				{
					outputFile = null;
				}
				else {
					outputFile = new FileOutputStream(outputFullName, false);
				}
			}
			else {
				outputFile = new FileOutputStream(outputFullName);
			}

			if( outputFile != null ) {	
				fileWriter = outputFile;
				output = new PrintStream( fileWriter );
			}
			else {
				fileWriter = null;
				output = null;
			}

			if( outputFullName.endsWith( ".bash" ) ) {
				file.setExecutable( true );
				file.setExecutable( true, false );
			}
		}
		catch( FileNotFoundException e ) {
			System.err.append( S_ProcName + "Could not resolve part of the file name \"" + outputFullName + "\"\n");
			CFLib.beep();
			fileWriter = null;
			output = null;
		}

		genEngine.getLog().message( "Manufacturing " + outputWorkName );
	}

	public static void createDirectory(String fullDirPath)
	{
		File ultimateGoal = new File( fullDirPath );
		ultimateGoal.mkdirs();
	}


	/**
	 *	Wrapper for the BufferedWriter output stream
	 */
	public void write( int c)
	{
		if( output != null ) {
			output.append( Integer.toString(c) );
		}
	}

	public void write( String s )
	{
		if( output != null ) {
			output.append( s );
		}
	}


	public MssCFCounter addCounter( String name ) {
		final String S_ProcName = "MssCFGenContext.addCounter() ";
		if( ( name == null ) || ( name.length() == 0 ) ) {
			throw new RuntimeException( S_ProcName + "Parameter 1 \"name\" is null or empty" );
		}

		if( counterMap.containsKey( name ) ) {
			throw new RuntimeException( S_ProcName + "Counter \"" + name + "\" already exists" );
		}

		MssCFCounter newCounter = new MssCFCounter( name );
		counterMap.put( newCounter.getName(), newCounter );

		return( newCounter );
	}

	public MssCFCounter getCounter( String name ) {
		final String S_ProcName = "MssCFGenContext.getCounter() ";
		if ((name == null) || (name.length() == 0))
		{
			throw new RuntimeException(S_ProcName + "Parameter 1 \"name\" is null or empty");
		}

		MssCFCounter found = null;
		if (counterMap.containsKey(name))
		{
			found = counterMap.get( name );
		}
		else
		{
			MssCFGenContext probe = this;
			while( ( found == null ) && ( probe.prevContext != null ) ) {
				probe = probe.prevContext;
				found = probe.getCounter( name );
			}
		}

		return( found );
	}
}msscf;
