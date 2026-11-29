// Description: Java 25 base object instance implementation for GenFile

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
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
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikbobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;
import server.markhome.cf.CFXmlUtil;
import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;
import com.github.msobkow.cfcore.MssCF.MssCFEngine;
import com.github.msobkow.cfcore.MssCF.MssCFGelCompiler;
import com.github.msobkow.cfcore.MssCF.MssCFGenContext;

public class GiKbGenFileObj
	extends GiKbGenRuleObj
	implements IGiKbGenFileObj
{
	protected IGiKbGelExecutableObj optionalComponentsSrcBundleGel;
	protected IGiKbGelExecutableObj optionalComponentsBasePackageGel;
	protected IGiKbGelExecutableObj optionalComponentsModuleNameGel;
	protected IGiKbGelExecutableObj optionalComponentsSubPackageGel;
	protected IGiKbGelExecutableObj optionalComponentsExpClassGel;
	protected IGiKbGelExecutableObj optionalComponentsExpKeyNameGel;
	protected IGiKbGelExecutableObj optionalComponentsExpFileNameGel;

	public GiKbGenFileObj() {
		super();
	}

	public GiKbGenFileObj( IGiKbSchemaObj argSchema ) {
		super( argSchema );
	}

	@Override
	public int getClassCode() {
		return( ((IGiKbSchemaObj)schema).getGenFileTableObj().getClassCode() );
	}

	@Override
	public String getGenDefName() {
		return( "GenFile" );
	}

	@Override
	public ICFAnyObj getObjScope() {
		return( super.getObjScope() );
	}

	@Override
	public String getObjName() {
		String objName;
		objName = getRequiredName();
		return( objName );
	}

	@Override
	public ICFAnyObj getObjQualifier( Class qualifyingClass ) {
		ICFAnyObj container = this;
		if( qualifyingClass != null ) {
			while( container != null ) {
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				else if( qualifyingClass.isInstance( container ) ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		else {
			while( container != null ) {
				if( container instanceof IGiKbClusterObj ) {
					break;
				}
				else if( container instanceof IGiKbTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
	}

	@Override
	public ICFAnyObj getNamedObject( String objName ) {
		String nextName;
		String remainingName;
		ICFAnyObj subObj = null;
		ICFAnyObj retObj;
		int nextDot = objName.indexOf( '.' );
		if( nextDot >= 0 ) {
			nextName = objName.substring( 0, nextDot );
			remainingName = objName.substring( nextDot + 1 );
		}
		else {
			nextName = objName;
			remainingName = null;
		}
		if( remainingName == null ) {
			retObj = subObj;
		}
		else if( subObj == null ) {
			retObj = null;
		}
		else {
			retObj = subObj.getNamedObject( remainingName );
		}
		return( retObj );
	}

	@Override
	public String getObjQualifiedName() {
		String qualName = getObjName();
		ICFAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof IGiKbClusterObj ) {
				container = null;
			}
			else if( container instanceof IGiKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				qualName = containerName + "." + qualName;
				container = container.getObjScope();
			}
		}
		return( qualName );
	}

	@Override
	public IGiKbGenItemObj realise() {
		IGiKbGenFileObj retobj = ((IGiKbSchemaObj)getSchema()).getGenFileTableObj().realiseGenFile(
			(IGiKbGenFileObj)this );
		return( (IGiKbGenItemObj)retobj );
	}

	@Override
	public void forget() {
		((IGiKbSchemaObj)getSchema()).getGenFileTableObj().reallyDeepDisposeGenFile( (IGiKbGenFileObj)this );
	}

	@Override
	public IGiKbGenItemObj read() {
		IGiKbGenFileObj retobj = ((IGiKbSchemaObj)getSchema()).getGenFileTableObj().readGenFileByItemIdIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredCartridgeId(),
			getPKey().getRequiredItemId(), false );
		return( (IGiKbGenItemObj)retobj );
	}

	@Override
	public IGiKbGenItemObj read( boolean forceRead ) {
		IGiKbGenFileObj retobj = ((IGiKbSchemaObj)getSchema()).getGenFileTableObj().readGenFileByItemIdIdx( getPKey().getRequiredTenantId(),
			getPKey().getRequiredCartridgeId(),
			getPKey().getRequiredItemId(), forceRead );
		return( (IGiKbGenItemObj)retobj );
	}

	@Override
	public IGiKbGenFileTableObj getGenFileTable() {
		return( ((IGiKbSchemaObj)getSchema()).getGenFileTableObj() );
	}

	@Override
	public IGiKbGenItem getRec() {
		if( rec == null ) {
			if( isNew ) {
				rec = getSchema().getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newRec();
			}
			else {
				// Read the data rec via the backing store
				rec = getSchema().getGiKbBackingStore().getTableGenFile().readDerivedByItemIdIdx( ((IGiKbSchemaObj)getSchema()).getAuthorization(),
						getPKey().getRequiredTenantId(),
						getPKey().getRequiredCartridgeId(),
						getPKey().getRequiredItemId() );
				if( rec != null ) {
					copyRecToPKey();
				}
			}
		}
		return( rec );
	}

	@Override
	public void setRec( IGiKbGenItem value ) {
		if( ! ( ( value == null ) || ! ( value instanceof IGiKbGenFile ) ) ) {
			throw new CFUnsupportedClassException( getClass(),
				"setRec",
				"value",
				value,
				"GiKbGenFileRec" );
		}
		rec = value;
		copyRecToPKey();
		requiredOwnerTenant = null;
		requiredContainerCartridge = null;
		requiredLookupRuleType = null;
		requiredLookupToolSet = null;
		optionalLookupScopeDef = null;
		requiredLookupGenDef = null;
		optionalLookupProbe = null;
	}

	@Override
	public IGiKbGenFile getGenFileRec() {
		return( (IGiKbGenFile)getRec() );
	}

	@Override
	public IGiKbGenItemEditObj beginEdit() {
		if( edit != null ) {
			throw new CFEditAlreadyOpenException( getClass(), "beginEdit" );
		}
		IGiKbGenFileObj lockobj;
		if( getIsNew() ) {
			lockobj = (IGiKbGenFileObj)this;
		}
		else {
			lockobj = ((IGiKbSchemaObj)getSchema()).getGenFileTableObj().lockGenFile( getPKey() );
		}
		edit = ((IGiKbSchemaObj)getSchema()).getGenFileTableObj().newEditInstance( lockobj );
		return( (IGiKbGenItemEditObj)edit );
	}

	@Override
	public IGiKbGenFileEditObj getEditAsGenFile() {
		return( (IGiKbGenFileEditObj)edit );
	}

	@Override
	public long getRequiredTenantId() {
		return( getPKey().getRequiredTenantId() );
	}

	@Override
	public long getRequiredCartridgeId() {
		return( getPKey().getRequiredCartridgeId() );
	}

	@Override
	public long getRequiredItemId() {
		return( getPKey().getRequiredItemId() );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsSrcBundleGel() {
		return( getOptionalComponentsSrcBundleGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsSrcBundleGel( boolean forceRead ) {
		if( ( optionalComponentsSrcBundleGel == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getGenFileRec().getOptionalSourceBundleTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalSourceBundleGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalSourceBundleGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalComponentsSrcBundleGel = ((IGiKbSchemaObj)getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileRec().getOptionalSourceBundleTenantId(),
					getGenFileRec().getOptionalSourceBundleGelCacheId(),
					getGenFileRec().getOptionalSourceBundleGelId(), forceRead );
			}
		}
		return( optionalComponentsSrcBundleGel );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsBasePackageGel() {
		return( getOptionalComponentsBasePackageGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsBasePackageGel( boolean forceRead ) {
		if( ( optionalComponentsBasePackageGel == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getGenFileRec().getOptionalBasePackageTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalBasePackageGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalBasePackageGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalComponentsBasePackageGel = ((IGiKbSchemaObj)getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileRec().getOptionalBasePackageTenantId(),
					getGenFileRec().getOptionalBasePackageGelCacheId(),
					getGenFileRec().getOptionalBasePackageGelId(), forceRead );
			}
		}
		return( optionalComponentsBasePackageGel );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsModuleNameGel() {
		return( getOptionalComponentsModuleNameGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsModuleNameGel( boolean forceRead ) {
		if( ( optionalComponentsModuleNameGel == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getGenFileRec().getOptionalModuleNameTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalModuleNameGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalModuleNameGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalComponentsModuleNameGel = ((IGiKbSchemaObj)getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileRec().getOptionalModuleNameTenantId(),
					getGenFileRec().getOptionalModuleNameGelCacheId(),
					getGenFileRec().getOptionalModuleNameGelId(), forceRead );
			}
		}
		return( optionalComponentsModuleNameGel );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsSubPackageGel() {
		return( getOptionalComponentsSubPackageGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsSubPackageGel( boolean forceRead ) {
		if( ( optionalComponentsSubPackageGel == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getGenFileRec().getOptionalSubPackageTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalSubPackageGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalSubPackageGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalComponentsSubPackageGel = ((IGiKbSchemaObj)getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileRec().getOptionalSubPackageTenantId(),
					getGenFileRec().getOptionalSubPackageGelCacheId(),
					getGenFileRec().getOptionalSubPackageGelId(), forceRead );
			}
		}
		return( optionalComponentsSubPackageGel );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsExpClassGel() {
		return( getOptionalComponentsExpClassGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsExpClassGel( boolean forceRead ) {
		if( ( optionalComponentsExpClassGel == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getGenFileRec().getOptionalExpansionClassNameTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalExpansionClassNameGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalExpansionClassNameGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalComponentsExpClassGel = ((IGiKbSchemaObj)getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileRec().getOptionalExpansionClassNameTenantId(),
					getGenFileRec().getOptionalExpansionClassNameGelCacheId(),
					getGenFileRec().getOptionalExpansionClassNameGelId(), forceRead );
			}
		}
		return( optionalComponentsExpClassGel );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsExpKeyNameGel() {
		return( getOptionalComponentsExpKeyNameGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsExpKeyNameGel( boolean forceRead ) {
		if( ( optionalComponentsExpKeyNameGel == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getGenFileRec().getOptionalExpansionKeyNameTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalExpansionKeyNameGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalExpansionKeyNameGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalComponentsExpKeyNameGel = ((IGiKbSchemaObj)getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileRec().getOptionalExpansionKeyNameTenantId(),
					getGenFileRec().getOptionalExpansionKeyNameGelCacheId(),
					getGenFileRec().getOptionalExpansionKeyNameGelId(), forceRead );
			}
		}
		return( optionalComponentsExpKeyNameGel );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsExpFileNameGel() {
		return( getOptionalComponentsExpFileNameGel( false ) );
	}

	@Override
	public IGiKbGelExecutableObj getOptionalComponentsExpFileNameGel( boolean forceRead ) {
		if( ( optionalComponentsExpFileNameGel == null ) || forceRead ) {
			boolean anyMissing = false;
			if( getGenFileRec().getOptionalExpansionFileNameTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalExpansionFileNameGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileRec().getOptionalExpansionFileNameGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				optionalComponentsExpFileNameGel = ((IGiKbSchemaObj)getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileRec().getOptionalExpansionFileNameTenantId(),
					getGenFileRec().getOptionalExpansionFileNameGelCacheId(),
					getGenFileRec().getOptionalExpansionFileNameGelId(), forceRead );
			}
		}
		return( optionalComponentsExpFileNameGel );
	}

	@Override
	public String getOptionalGenerateOnce() {
		return( getGenFileRec().getOptionalGenerateOnce() );
	}

	@Override
	public String getOptionalSourceBundle() {
		return( getGenFileRec().getOptionalSourceBundle() );
	}

	@Override
	public Long getOptionalSourceBundleTenantId() {
		return( getGenFileRec().getOptionalSourceBundleTenantId() );
	}

	@Override
	public Long getOptionalSourceBundleGelCacheId() {
		return( getGenFileRec().getOptionalSourceBundleGelCacheId() );
	}

	@Override
	public Long getOptionalSourceBundleGelId() {
		return( getGenFileRec().getOptionalSourceBundleGelId() );
	}

	@Override
	public String getOptionalModuleName() {
		return( getGenFileRec().getOptionalModuleName() );
	}

	@Override
	public Long getOptionalModuleNameTenantId() {
		return( getGenFileRec().getOptionalModuleNameTenantId() );
	}

	@Override
	public Long getOptionalModuleNameGelCacheId() {
		return( getGenFileRec().getOptionalModuleNameGelCacheId() );
	}

	@Override
	public Long getOptionalModuleNameGelId() {
		return( getGenFileRec().getOptionalModuleNameGelId() );
	}

	@Override
	public String getOptionalBasePackageName() {
		return( getGenFileRec().getOptionalBasePackageName() );
	}

	@Override
	public Long getOptionalBasePackageTenantId() {
		return( getGenFileRec().getOptionalBasePackageTenantId() );
	}

	@Override
	public Long getOptionalBasePackageGelCacheId() {
		return( getGenFileRec().getOptionalBasePackageGelCacheId() );
	}

	@Override
	public Long getOptionalBasePackageGelId() {
		return( getGenFileRec().getOptionalBasePackageGelId() );
	}

	@Override
	public String getOptionalSubPackageName() {
		return( getGenFileRec().getOptionalSubPackageName() );
	}

	@Override
	public Long getOptionalSubPackageTenantId() {
		return( getGenFileRec().getOptionalSubPackageTenantId() );
	}

	@Override
	public Long getOptionalSubPackageGelCacheId() {
		return( getGenFileRec().getOptionalSubPackageGelCacheId() );
	}

	@Override
	public Long getOptionalSubPackageGelId() {
		return( getGenFileRec().getOptionalSubPackageGelId() );
	}

	@Override
	public String getOptionalExpansionClassName() {
		return( getGenFileRec().getOptionalExpansionClassName() );
	}

	@Override
	public Long getOptionalExpansionClassNameTenantId() {
		return( getGenFileRec().getOptionalExpansionClassNameTenantId() );
	}

	@Override
	public Long getOptionalExpansionClassNameGelCacheId() {
		return( getGenFileRec().getOptionalExpansionClassNameGelCacheId() );
	}

	@Override
	public Long getOptionalExpansionClassNameGelId() {
		return( getGenFileRec().getOptionalExpansionClassNameGelId() );
	}

	@Override
	public String getOptionalExpansionKeyName() {
		return( getGenFileRec().getOptionalExpansionKeyName() );
	}

	@Override
	public Long getOptionalExpansionKeyNameTenantId() {
		return( getGenFileRec().getOptionalExpansionKeyNameTenantId() );
	}

	@Override
	public Long getOptionalExpansionKeyNameGelCacheId() {
		return( getGenFileRec().getOptionalExpansionKeyNameGelCacheId() );
	}

	@Override
	public Long getOptionalExpansionKeyNameGelId() {
		return( getGenFileRec().getOptionalExpansionKeyNameGelId() );
	}

	@Override
	public String getOptionalExpansionFileName() {
		return( getGenFileRec().getOptionalExpansionFileName() );
	}

	@Override
	public Long getOptionalExpansionFileNameTenantId() {
		return( getGenFileRec().getOptionalExpansionFileNameTenantId() );
	}

	@Override
	public Long getOptionalExpansionFileNameGelCacheId() {
		return( getGenFileRec().getOptionalExpansionFileNameGelCacheId() );
	}

	@Override
	public Long getOptionalExpansionFileNameGelId() {
		return( getGenFileRec().getOptionalExpansionFileNameGelId() );
	}

	public static IGiKbGelExecutableObj getSrcBundleBin( MssCFGelCompiler gelCompiler, IGiKbGenFileObj genFile ) {
		final String S_ProcName = "GiKbGenFileObj.getSrcBundleBin() ";
		IGiKbGelExecutableObj bin = genFile.getOptionalComponentsSrcBundleGel();
		if( bin == null ) {
			String execName = genFile.getRequiredLookupToolSet().getRequiredName()
				+ "::" + genFile.getRequiredLookupRuleType().getRequiredName()
				+ "::" + (( genFile.getOptionalLookupScopeDef() == null ) ? "Object" : genFile.getOptionalLookupScopeDef().getRequiredName() )
				+ "::" + genFile.getRequiredLookupGenDef().getRequiredName()
				+ "::" + genFile.getRequiredName()
				+ "::SrcBundle";
			String source = genFile.getOptionalSourceBundle();
			bin = gelCompiler.compileExecutable( execName, source );
			if( bin == null ) {
				throw new RuntimeException( S_ProcName + "Could not compile SrcBundle GEL executable from source \"" + source + "\"" );
			}

			IGiKbGenFileEditObj editFile = genFile.getEditAsGenFile();
			if( editFile != null ) {
				editFile.setOptionalComponentsSrcBundleGel( bin );
			}
			else {
				editFile = (IGiKbGenFileEditObj)genFile.beginEdit();
				editFile.setOptionalComponentsSrcBundleGel( bin );
				editFile.update();
				editFile = null;
			}
		}
		return( bin );
	}

	public static IGiKbGelExecutableObj getBasePackageBin( MssCFGelCompiler gelCompiler, IGiKbGenFileObj genFile ) {
		final String S_ProcName = "GiKbGenFileObj.getBasePackageBin() ";
		IGiKbGelExecutableObj bin = genFile.getOptionalComponentsBasePackageGel();
		if( bin == null ) {
			String execName = genFile.getRequiredLookupToolSet().getRequiredName()
				+ "::" + genFile.getRequiredLookupRuleType().getRequiredName()
				+ "::" + (( genFile.getOptionalLookupScopeDef() == null ) ? "Object" : genFile.getOptionalLookupScopeDef().getRequiredName() )
				+ "::" + genFile.getRequiredLookupGenDef().getRequiredName()
				+ "::" + genFile.getRequiredName()
				+ "::BasePackage";
			String source = genFile.getOptionalBasePackageName();
			bin = gelCompiler.compileExecutable( execName, source );
			if( bin == null ) {
				throw new RuntimeException( S_ProcName + "Could not compile BasePackageName GEL executable from source \"" + source + "\"" );
			}

			IGiKbGenFileEditObj editFile = genFile.getEditAsGenFile();
			if( editFile != null ) {
				editFile.setOptionalComponentsBasePackageGel( bin );
			}
			else {
				editFile = (IGiKbGenFileEditObj)genFile.beginEdit();
				editFile.setOptionalComponentsBasePackageGel( bin );
				editFile.update();
				editFile = null;
			}
		}
		return( bin );
	}

	public static IGiKbGelExecutableObj getModuleNameBin( MssCFGelCompiler gelCompiler, IGiKbGenFileObj genFile ) {
		final String S_Empty = "";
		final String S_ProcName = "GiKbGenFileObj.getModuleNameBin() ";
		IGiKbGelExecutableObj bin = genFile.getOptionalComponentsModuleNameGel();
		if( bin == null ) {
			String execName = genFile.getRequiredLookupToolSet().getRequiredName()
				+ "::" + genFile.getRequiredLookupRuleType().getRequiredName()
				+ "::" + (( genFile.getOptionalLookupScopeDef() == null ) ? "Object" : genFile.getOptionalLookupScopeDef().getRequiredName() )
				+ "::" + genFile.getRequiredLookupGenDef().getRequiredName()
				+ "::" + genFile.getRequiredName()
				+ "::ModuleName";
			String source = genFile.getOptionalModuleName();
			if( source == null ) {
				source = S_Empty;
			}

			bin = gelCompiler.compileExecutable( execName, source );
			if( bin == null ) {
				throw new RuntimeException( S_ProcName + "Could not compile ModuleName GEL executable from source \"" + source + "\"" );
			}

			IGiKbGenFileEditObj editFile = genFile.getEditAsGenFile();
			if( editFile != null ) {
				editFile.setOptionalComponentsModuleNameGel( bin );
			}
			else {
				editFile = (IGiKbGenFileEditObj)genFile.beginEdit();
				editFile.setOptionalComponentsModuleNameGel( bin );
				editFile.update();
				editFile = null;
			}
		}
		return( bin );
	}

	public static IGiKbGelExecutableObj getSubPackageBin( MssCFGelCompiler gelCompiler, IGiKbGenFileObj genFile ) {
		final String S_ProcName = "GiKbGenFileObj.getSubPackageBin() ";
		IGiKbGelExecutableObj bin = genFile.getOptionalComponentsSubPackageGel();
		if( bin == null ) {
			String execName = genFile.getRequiredLookupToolSet().getRequiredName()
				+ "::" + genFile.getRequiredLookupRuleType().getRequiredName()
				+ "::" + (( genFile.getOptionalLookupScopeDef() == null ) ? "Object" : genFile.getOptionalLookupScopeDef().getRequiredName() )
				+ "::" + genFile.getRequiredLookupGenDef().getRequiredName()
				+ "::" + genFile.getRequiredName()
				+ "::SubPackage";
			String source = genFile.getOptionalSubPackageName();
			bin = gelCompiler.compileExecutable( execName, source );
			if( bin == null ) {
				throw new RuntimeException( S_ProcName + "Could not compile SubPackage GEL executable from source \"" + source + "\"" );
			}

			IGiKbGenFileEditObj editFile = genFile.getEditAsGenFile();
			if( editFile != null ) {
				editFile.setOptionalComponentsSubPackageGel( bin );
			}
			else {
				editFile = (IGiKbGenFileEditObj)genFile.beginEdit();
				editFile.setOptionalComponentsSubPackageGel( bin );
				editFile.update();
				editFile = null;
			}
		}
		return( bin );
	}

	public static IGiKbGelExecutableObj getExpClassBin( MssCFGelCompiler gelCompiler, IGiKbGenFileObj genFile ) {
		final String S_ProcName = "GiKbGenFileObj.getExpClassBin() ";
		IGiKbGelExecutableObj bin = genFile.getOptionalComponentsExpClassGel();
		if( bin == null ) {
			String execName = genFile.getRequiredLookupToolSet().getRequiredName()
				+ "::" + genFile.getRequiredLookupRuleType().getRequiredName()
				+ "::" + (( genFile.getOptionalLookupScopeDef() == null ) ? "Object" : genFile.getOptionalLookupScopeDef().getRequiredName() )
				+ "::" + genFile.getRequiredLookupGenDef().getRequiredName()
				+ "::" + genFile.getRequiredName()
				+ "::ExpClass";
			String source = genFile.getOptionalExpansionClassName();
			bin = gelCompiler.compileExecutable( execName, source );
			if( bin == null ) {
				throw new RuntimeException( S_ProcName + "Could not compile ExpClass GEL executable from source \"" + source + "\"" );
			}

			IGiKbGenFileEditObj editFile = genFile.getEditAsGenFile();
			if( editFile != null ) {
				editFile.setOptionalComponentsExpClassGel( bin );
			}
			else {
				editFile = (IGiKbGenFileEditObj)genFile.beginEdit();
				editFile.setOptionalComponentsExpClassGel( bin );
				editFile.update();
				editFile = null;
			}
		}
		return( bin );
	}

	public static IGiKbGelExecutableObj getExpKeyNameBin( MssCFGelCompiler gelCompiler, IGiKbGenFileObj genFile ) {
		final String S_ProcName = "GiKbGenFileObj.getExpKeyNameBin() ";
		IGiKbGelExecutableObj bin = genFile.getOptionalComponentsExpKeyNameGel();
		if( bin == null ) {
			String execName = genFile.getRequiredLookupToolSet().getRequiredName()
				+ "::" + genFile.getRequiredLookupRuleType().getRequiredName()
				+ "::" + (( genFile.getOptionalLookupScopeDef() == null ) ? "Object" : genFile.getOptionalLookupScopeDef().getRequiredName() )
				+ "::" + genFile.getRequiredLookupGenDef().getRequiredName()
				+ "::" + genFile.getRequiredName()
				+ "::ExpKeyName";
			String source = genFile.getOptionalExpansionKeyName();
			bin = gelCompiler.compileExecutable( execName, source );
			if( bin == null ) {
				throw new RuntimeException( S_ProcName + "Could not compile ExpKeyName GEL executable from source \"" + source + "\"" );
			}

			IGiKbGenFileEditObj editFile = genFile.getEditAsGenFile();
			if( editFile != null ) {
				editFile.setOptionalComponentsExpKeyNameGel( bin );
			}
			else {
				editFile = (IGiKbGenFileEditObj)genFile.beginEdit();
				editFile.setOptionalComponentsExpKeyNameGel( bin );
				editFile.update();
				editFile = null;
			}
		}
		return( bin );
	}

	public static IGiKbGelExecutableObj getExpFileNameBin( MssCFGelCompiler gelCompiler, IGiKbGenFileObj genFile ) {
		final String S_ProcName = "GiKbGenFileObj.getExpFileNameBin() ";
		IGiKbGelExecutableObj bin = genFile.getOptionalComponentsExpFileNameGel();
		if( bin == null ) {
			String execName = genFile.getRequiredLookupToolSet().getRequiredName()
				+ "::" + genFile.getRequiredLookupRuleType().getRequiredName()
				+ "::" + (( genFile.getOptionalLookupScopeDef() == null ) ? "Object" : genFile.getOptionalLookupScopeDef().getRequiredName() )
				+ "::" + genFile.getRequiredLookupGenDef().getRequiredName()
				+ "::" + genFile.getRequiredName()
				+ "::ExpansionFileName";
			String source = genFile.getOptionalExpansionFileName();
			bin = gelCompiler.compileExecutable( execName, source );
			if( bin == null ) {
				throw new RuntimeException( S_ProcName + "Could not compile ExpFileName GEL executable from source \"" + source + "\"" );
			}

			IGiKbGenFileEditObj editFile = genFile.getEditAsGenFile();
			if( editFile != null ) {
				editFile.setOptionalComponentsExpFileNameGel( bin );
			}
			else {
				editFile = (IGiKbGenFileEditObj)genFile.beginEdit();
				editFile.setOptionalComponentsExpFileNameGel( bin );
				editFile.update();
				editFile = null;
			}
		}
		return( bin );
	}
}
