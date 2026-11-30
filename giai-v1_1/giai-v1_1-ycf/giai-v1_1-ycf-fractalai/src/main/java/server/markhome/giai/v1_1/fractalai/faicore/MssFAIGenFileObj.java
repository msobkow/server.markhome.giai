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

import java.lang.reflect.*;
import java.io.*;
import java.net.*;
import java.security.cert.*;
import java.text.*;
import java.util.*;

import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKb.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;

public class MssCFGenFileObj
extends CFGenKbGenFileObj
{
	public String evaluateProjectDirName( MssCFGenContext genContext, ICFLibAnyObj genDef ) {
		return( "overload_me_please" );
	}

	public MssCFGenFileObj() {
		super();
	}

	public MssCFGenFileObj(MssCFEngine engine) {
		super( engine );
	}

	public String getBody( MssCFGenContext genContext ) {
		final String S_ProcName = "MssCFGenFileObj.getBody() ";
		ICFGenKbGelInstructionObj bodyBin = CFGenKbGenFileObj.getBodyBin( genContext.getGenEngine().getGelCompiler(), this);
		if( bodyBin == null ) {
			throw new RuntimeException( S_ProcName + "Could not resolve compiled Body GEL executable" );
		}
		String body = bodyBin.expand( genContext );
		return( body );
	}

	public String getSrcBundle( MssCFGenContext genContext ) {
		ICFGenKbGelInstructionObj sourceBundleBin = CFGenKbGenFileObj.getSrcBundleBin(genContext.getGenEngine().getGelCompiler(), this);
		String sourceBundle = sourceBundleBin.expand( genContext );
		return( sourceBundle );
	}

	public String getModuleName( MssCFGenContext genContext ) {
		ICFGenKbGelInstructionObj moduleNameBin = CFGenKbGenFileObj.getModuleNameBin(genContext.getGenEngine().getGelCompiler(), this);
		String moduleName = moduleNameBin.expand( genContext );
		return( moduleName );
	}

	public String getBasePackage( MssCFGenContext genContext ) {
		ICFGenKbGelInstructionObj basePackageBin = CFGenKbGenFileObj.getBasePackageBin(genContext.getGenEngine().getGelCompiler(), this);
		String basePackage = basePackageBin.expand( genContext );
		return( basePackage );
	}

	public String getSubPackage( MssCFGenContext genContext ) {
		ICFGenKbGelInstructionObj subPackageBin = CFGenKbGenFileObj.getSubPackageBin(genContext.getGenEngine().getGelCompiler(), this);
		String subPackage = subPackageBin.expand( genContext );
		return( subPackage );
	}

	public String getExpansionClassName( MssCFGenContext genContext ) {
		ICFGenKbGelInstructionObj expansionClassNameBin = CFGenKbGenFileObj.getExpClassBin(genContext.getGenEngine().getGelCompiler(), this);
		String expansionClassName = expansionClassNameBin.expand( genContext );
		return( expansionClassName );
	}

	public String getExpansionKeyName( MssCFGenContext genContext ) {
		ICFGenKbGelInstructionObj expansionKeyNameBin = CFGenKbGenFileObj.getExpKeyNameBin(genContext.getGenEngine().getGelCompiler(), this);
		String expansionKeyName = expansionKeyNameBin.expand( genContext );
		return( expansionKeyName );
	}

	public String getExpansionFileName( MssCFGenContext genContext ) {
		ICFGenKbGelInstructionObj expansionFileNameBin = CFGenKbGenFileObj.getExpFileNameBin(genContext.getGenEngine().getGelCompiler(), this);
		String expansionFileName = expansionFileNameBin.expand( genContext );
		return( expansionFileName );
	}

	public String expandBody(MssCFGenContext genContext)
	{
		Boolean needFile = false;
		final String S_ProcName = "MssCFGenFile.expandBody() ";
		final String S_Empty = "";
		final String S_True = "true";
		final String S_False = "false";
		final String S_Yes = "yes";
		final String S_No = "no";

		String generateOnce = getOptionalGenerateOnce();

		String moduleName = getModuleName( genContext );
		// if( moduleName == null ) {
			moduleName = S_Empty;
		// }

		String rootGenDir = genContext.getRootGenDir();

		String sourceBundle = getSrcBundle( genContext );

		String basePackage = getBasePackage( genContext );
		if (basePackage == null) {
			throw new RuntimeException(S_ProcName + "Could not get base-package name for generating GenFile( \""
				+ getRequiredLookupToolSet().getRequiredName()
				+ "\", \""
				+ ((getOptionalLookupScopeDef() != null)
					? getOptionalLookupScopeDef().getRequiredName()
					: "")
				+ "\", \""
				+ getRequiredLookupGenDef().getRequiredName()
				+ "\", \""
				+ getRequiredName()
				+ "\" )");
		}

		String subPackage = getSubPackage( genContext );
		if ((subPackage != null) && (subPackage.length() == 0)) {
			subPackage = null;
		}

		String fileClass = getExpansionClassName( genContext );
		if ((fileClass == null) || (fileClass.length() == 0)) {
			throw new RuntimeException(S_ProcName + "Could not get class name for generating GenFile( \""
				+ getRequiredLookupToolSet().getRequiredName()
				+ "\", \""
				+ ((getOptionalLookupScopeDef() != null)
					? getOptionalLookupScopeDef().getRequiredName()
					: "")
				+ "\", \""
				+ getRequiredLookupGenDef().getRequiredName()
				+ "\", \""
				+ getRequiredName()
				+ "\" )");
		}

		String fileKey = getExpansionKeyName( genContext );
		if ((fileKey == null) || (fileKey.length() == 0)) {
			System.out.append(S_ProcName + "Could not get key for generating GenFile( \""
				+ getRequiredLookupToolSet().getRequiredName()
				+ "\", \""
				+ ((getOptionalLookupScopeDef() != null)
					? getOptionalLookupScopeDef().getRequiredName()
					: "")
				+ "\", \""
				+ getRequiredLookupGenDef().getRequiredName()
				+ "\", \""
				+ getRequiredName()
				+ "\" )");
			return (null);
		}

		String buildString = genContext.getGeneratingBuild();

		ICFLibAnyObj genDef = genContext.getGenDef();
		if (genDef == null) {
			throw new RuntimeException(S_ProcName + "genContext.GenDef returned null");
		}

		String projectDirName = evaluateProjectDirName( genContext, genDef );
		if (projectDirName == null) {
			throw new RuntimeException(S_ProcName + "Could not get project directory name");
		}

		String dirSep = File.separator;

		String baseWorkDir;
//		if ((sourceBundle != null) && (sourceBundle.length() > 0)) {
//			baseWorkDir = sourceBundle + dirSep + projectDirName;
//		}
//		else {
//			baseWorkDir = "src" + dirSep + projectDirName;
//		}

		String baseGenDir = rootGenDir;
//		if( rootGenDir.endsWith( dirSep ) || rootGenDir.endsWith("/") || rootGenDir.endsWith("\\") ) {
//			baseGenDir = rootGenDir + baseWorkDir;
//		}
//		else {
//			baseGenDir = rootGenDir + dirSep + baseWorkDir;
//		}

		String srcFileDir;
		String fullPackage;
		if ((basePackage != null) && (basePackage.length() != 0)) {
			if (subPackage != null) {
				fullPackage = basePackage + "." + subPackage;
				if( moduleName.length() > 0 ) {
					srcFileDir = basePackage + dirSep + moduleName.replace( '.', dirSep.charAt(0) ) + dirSep + subPackage.replace( '.', dirSep.charAt(0) );
				}
				else {
					srcFileDir = basePackage + dirSep + subPackage.replace( '.', dirSep.charAt(0) );
				}
			}
			else {
				fullPackage = basePackage;
				if( moduleName.length() > 0 ) {
					srcFileDir = basePackage + dirSep + moduleName.replace( '.', dirSep.charAt(0) );
				}
				else {
					srcFileDir = basePackage;
				}
			}
		}
		else {
			if (subPackage != null) {
				fullPackage = subPackage;
				if( moduleName.length() > 0 ) {
					srcFileDir = moduleName + dirSep + subPackage.replace( '.', dirSep.charAt(0) );
				}
				else {
					srcFileDir = subPackage.replace( '.', dirSep.charAt(0) );
				}
			}
			else {
				fullPackage = "";
				srcFileDir = "";
			}
		}

		String srcFileName = getExpansionFileName( genContext );
		if ((srcFileName == null) || (srcFileName.length() == 0)) {
			System.out.append(S_ProcName + "Could not get the file name for generating " + fileKey + " support\n");
			return (null);
		}

		needFile = true;
		if (!needFile) {
			return ("");
		}

		// Make sure we have a valid compile before opening the file at all
		ICFGenKbGelInstructionObj bodyBin = CFGenKbGenFileObj.getBodyBin( genContext.getGenEngine().getGelCompiler(), this);

		try {
			genContext.openSourceFile(this,
				fileClass,
				sourceBundle,
				moduleName,
				fullPackage,
				baseGenDir,
				"", //baseWorkDir,
				srcFileDir,
				srcFileName,
				generateOnce );
		}
		catch (Exception e) {
			System.out.append(S_ProcName + "Could not open " + fileKey + " file for generation: " + e.getMessage() + "\n" );
			CFLib.beep();
			return (null);
		}

		String fileContents = null;
		String ret = baseGenDir + dirSep + srcFileName;
		try {
			fileContents = bodyBin.expand( genContext );
			if( srcFileName.endsWith( ".bat" ) ) {
				fileContents = fileContents.replace( "\n", "\r\n" );
				fileContents = fileContents.replace( "\r\r", "\r" );
			}
		}
		catch (Exception e) {
			ret = null;
			String msg = e.getMessage();
			if( msg != null ) {
				System.out.append(S_ProcName
						+ e.getClass().getSimpleName()
						+ " exception generating "
						+ fileKey
						+ " file \""
						+ baseGenDir + dirSep + srcFileName
						+ "\" -- " + msg + " -- Stack trace follows\n" );
			}
			else {
				System.out.append(S_ProcName
						+ e.getClass().getSimpleName()
						+ " exception generating "
						+ fileKey
						+ " file \""
						+ baseGenDir + dirSep + srcFileName
						+ "\" -- Stack trace follows\n" );

			}
			CFLib.beep();
	    	e.printStackTrace( /*_Log.getPrintStream()*/ );
		}

		//	If there were no problems expanding, write the contents of the file

		if (fileContents !=  null) {
			try {
				genContext.write(fileContents);
			}
			catch (Exception e) {
				ret = null;
				System.out.append(S_ProcName + "Error writing to " + fileKey + " file \""
					+ baseGenDir + dirSep + srcFileName
					+ "\" -- " + e.getMessage() + "\n" );
				CFLib.beep();
			}
		}

		try {
			genContext.closeSourceFile();
		}
		catch (Exception e) {
			ret = null;
			System.out.append(S_ProcName + "Error closing " + fileKey + " file \""
				+ baseGenDir + dirSep + srcFileName
				+ "\" -- " + e.getMessage() + "\n" );
			CFLib.beep();
		}

		return (ret);
	}
}msscf;
