// Description: Java 25 Table Object implementation for GenFile.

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

import server.markhome.giai.v1_1.gikb.gikbpub.*;
import server.markhome.giai.v1_1.gikb.gikbprot.*;
import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikbpubobj.*;
import server.markhome.giai.v1_1.gikb.gikbprotobj.*;

public class GiKbGenFileTableObj
	implements IGiKbGenFileTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGenFile.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGenFile.CLASS_CODE;
	private Map<IGiKbGenItemPKey, IGiKbGenFileObj> members;
	private Map<IGiKbGenItemPKey, IGiKbGenFileObj> allGenFile;
	private Map< IGiKbGenItemByTenantIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByTenantIdx;
	private Map< IGiKbGenItemByCartIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByCartIdx;
	private Map< IGiKbGenItemByRuleTypeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByRuleTypeIdx;
	private Map< IGiKbGenItemByToolSetIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByToolSetIdx;
	private Map< IGiKbGenItemByScopeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByScopeIdx;
	private Map< IGiKbGenItemByGenDefIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByGenDefIdx;
	private Map< IGiKbGenItemByAltIdxKey,
		IGiKbGenFileObj > indexByAltIdx;
	private Map< IGiKbGenItemByGelExecIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByGelExecIdx;
	private Map< IGiKbGenItemByProbeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByProbeIdx;
	private Map< IGiKbGenRuleByBodyIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByBodyIdx;
	private Map< IGiKbGenFileByXSrcBundleKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByXSrcBundle;
	private Map< IGiKbGenFileByXModNameKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByXModName;
	private Map< IGiKbGenFileByXBasePkgKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByXBasePkg;
	private Map< IGiKbGenFileByXSubPkgKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByXSubPkg;
	private Map< IGiKbGenFileByXExpClsNameKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByXExpClsName;
	private Map< IGiKbGenFileByXExpKeyNameKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByXExpKeyName;
	private Map< IGiKbGenFileByXExpFileNameKey,
		Map<IGiKbGenItemPKey, IGiKbGenFileObj > > indexByXExpFileName;
	public static String TABLE_NAME = "GenFile";
	public static String TABLE_DBNAME = "kbgenfile";

	public GiKbGenFileTableObj() {
		schema = null;
		members = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
		allGenFile = null;
		indexByTenantIdx = null;
		indexByCartIdx = null;
		indexByRuleTypeIdx = null;
		indexByToolSetIdx = null;
		indexByScopeIdx = null;
		indexByGenDefIdx = null;
		indexByAltIdx = null;
		indexByGelExecIdx = null;
		indexByProbeIdx = null;
		indexByBodyIdx = null;
		indexByXSrcBundle = null;
		indexByXModName = null;
		indexByXBasePkg = null;
		indexByXSubPkg = null;
		indexByXExpClsName = null;
		indexByXExpKeyName = null;
		indexByXExpFileName = null;
	}

	public GiKbGenFileTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
		allGenFile = null;
		indexByTenantIdx = null;
		indexByCartIdx = null;
		indexByRuleTypeIdx = null;
		indexByToolSetIdx = null;
		indexByScopeIdx = null;
		indexByGenDefIdx = null;
		indexByAltIdx = null;
		indexByGelExecIdx = null;
		indexByProbeIdx = null;
		indexByBodyIdx = null;
		indexByXSrcBundle = null;
		indexByXModName = null;
		indexByXBasePkg = null;
		indexByXSubPkg = null;
		indexByXExpClsName = null;
		indexByXExpKeyName = null;
		indexByXExpFileName = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbGenFileTableObj.getRuntimeClassCode();
	}	

	/**
	 *	Get the backing store schema's class code, which is hard-coded into the object hierarchy.
	 *
	 *	@return The hardcoded backing store class code for this object, which is only valid in that schema.
	 */
	public static int getBackingClassCode() {
		return( backingClassCode );
	}

	/**
	 *	Get the runtime class code for this table; this value is only stable after the application is fully initialized.
	 *
	 *	@return runtimeClassCode
	 */
	public static int getRuntimeClassCode() {
		return( runtimeClassCode );
	}

	/**
	 *	Set the runtime class code for this table; this is done only during application initialization by the SchemaObj's <tt>initClassCodes()</tt> static method,
	 *	which will only set the class codes once and never again.  Once set, the class codes are immutable within the application.
	 *	Application programmers should never invoke this method, so it has package access only.
	 *
	 *	@param	argNewClassCode	The runtime class code to be used by clients and integrated application logic to identify this table of this schema.
	 */
	static void setRuntimeClassCode(int argNewClassCode ) {
		if (argNewClassCode <= 0) {
			throw new CFArgumentUnderflowException(GiKbGenFileTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public IGiKbSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IGiKbSchemaObj value ) {
		schema = (IGiKbSchemaObj)value;
	}

	@Override
	public String getTableName() {
		return( TABLE_NAME );
	}

	@Override
	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	@Override
	public Class getObjQualifyingClass() {
		return( null );
	}


	@Override
	public void minimizeMemory() {
		allGenFile = null;
		indexByTenantIdx = null;
		indexByCartIdx = null;
		indexByRuleTypeIdx = null;
		indexByToolSetIdx = null;
		indexByScopeIdx = null;
		indexByGenDefIdx = null;
		indexByAltIdx = null;
		indexByGelExecIdx = null;
		indexByProbeIdx = null;
		indexByBodyIdx = null;
		indexByXSrcBundle = null;
		indexByXModName = null;
		indexByXBasePkg = null;
		indexByXSubPkg = null;
		indexByXExpClsName = null;
		indexByXExpKeyName = null;
		indexByXExpFileName = null;
		List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
		IGiKbGenFileObj cur = null;
		Iterator<IGiKbGenFileObj> iter = members.values().iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			toForget.add( cur );
		}
		iter = toForget.iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			cur.forget();
		}
	}
	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGenFileObj.
	 */
	@Override
	public IGiKbGenFileObj newInstance() {
		IGiKbGenFileObj inst = new GiKbGenFileObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGenFileObj.
	 */
	@Override
	public IGiKbGenFileEditObj newEditInstance( IGiKbGenFileObj orig ) {
		IGiKbGenFileEditObj edit = new GiKbGenFileEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGenFileObj realiseGenFile( IGiKbGenFileObj Obj ) {
		IGiKbGenFileObj obj = Obj;
		IGiKbGenItemPKey pkey = obj.getPKey();
		IGiKbGenFileObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGenFileObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IGiKbGenItemByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					indexByCartIdx.remove( keyCartIdx );
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					indexByRuleTypeIdx.remove( keyRuleTypeIdx );
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					indexByToolSetIdx.remove( keyToolSetIdx );
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					indexByScopeIdx.remove( keyScopeIdx );
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
				if( mapGenDefIdx != null ) {
					indexByGenDefIdx.remove( keyGenDefIdx );
				}
			}

			if( indexByAltIdx != null ) {
				IGiKbGenItemByAltIdxKey keyAltIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
				keyAltIdx.setRequiredName( keepObj.getRequiredName() );
				keyAltIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				keyAltIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				keyAltIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				indexByAltIdx.remove( keyAltIdx );
			}

			if( indexByGelExecIdx != null ) {
				IGiKbGenItemByGelExecIdxKey keyGelExecIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
				keyGelExecIdx.setOptionalGelExecutableTenantId( keepObj.getOptionalGelExecutableTenantId() );
				keyGelExecIdx.setOptionalGelExecutableGelCacheId( keepObj.getOptionalGelExecutableGelCacheId() );
				keyGelExecIdx.setOptionalGelExecutableId( keepObj.getOptionalGelExecutableId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
				if( mapGelExecIdx != null ) {
					indexByGelExecIdx.remove( keyGelExecIdx );
				}
			}

			if( indexByProbeIdx != null ) {
				IGiKbGenItemByProbeIdxKey keyProbeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
				keyProbeIdx.setOptionalProbeTenantId( keepObj.getOptionalProbeTenantId() );
				keyProbeIdx.setOptionalProbeCartridgeId( keepObj.getOptionalProbeCartridgeId() );
				keyProbeIdx.setOptionalProbeGenItemId( keepObj.getOptionalProbeGenItemId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
				if( mapProbeIdx != null ) {
					indexByProbeIdx.remove( keyProbeIdx );
				}
			}

			if( indexByBodyIdx != null ) {
				IGiKbGenRuleByBodyIdxKey keyBodyIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenRule().newByBodyIdxKey();
				keyBodyIdx.setOptionalBodyTenantId( keepObj.getOptionalBodyTenantId() );
				keyBodyIdx.setOptionalBodyGelCacheId( keepObj.getOptionalBodyGelCacheId() );
				keyBodyIdx.setOptionalBodyGelId( keepObj.getOptionalBodyGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapBodyIdx = indexByBodyIdx.get( keyBodyIdx );
				if( mapBodyIdx != null ) {
					indexByBodyIdx.remove( keyBodyIdx );
				}
			}

			if( indexByXSrcBundle != null ) {
				IGiKbGenFileByXSrcBundleKey keyXSrcBundle =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXSrcBundleKey();
				keyXSrcBundle.setOptionalSourceBundleTenantId( keepObj.getOptionalSourceBundleTenantId() );
				keyXSrcBundle.setOptionalSourceBundleGelCacheId( keepObj.getOptionalSourceBundleGelCacheId() );
				keyXSrcBundle.setOptionalSourceBundleGelId( keepObj.getOptionalSourceBundleGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXSrcBundle = indexByXSrcBundle.get( keyXSrcBundle );
				if( mapXSrcBundle != null ) {
					mapXSrcBundle.remove( keepObj.getPKey() );
					if( mapXSrcBundle.size() <= 0 ) {
						indexByXSrcBundle.remove( keyXSrcBundle );
					}
				}
			}

			if( indexByXModName != null ) {
				IGiKbGenFileByXModNameKey keyXModName =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXModNameKey();
				keyXModName.setOptionalModuleNameTenantId( keepObj.getOptionalModuleNameTenantId() );
				keyXModName.setOptionalModuleNameGelCacheId( keepObj.getOptionalModuleNameGelCacheId() );
				keyXModName.setOptionalModuleNameGelId( keepObj.getOptionalModuleNameGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXModName = indexByXModName.get( keyXModName );
				if( mapXModName != null ) {
					mapXModName.remove( keepObj.getPKey() );
					if( mapXModName.size() <= 0 ) {
						indexByXModName.remove( keyXModName );
					}
				}
			}

			if( indexByXBasePkg != null ) {
				IGiKbGenFileByXBasePkgKey keyXBasePkg =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXBasePkgKey();
				keyXBasePkg.setOptionalBasePackageTenantId( keepObj.getOptionalBasePackageTenantId() );
				keyXBasePkg.setOptionalBasePackageGelCacheId( keepObj.getOptionalBasePackageGelCacheId() );
				keyXBasePkg.setOptionalBasePackageGelId( keepObj.getOptionalBasePackageGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXBasePkg = indexByXBasePkg.get( keyXBasePkg );
				if( mapXBasePkg != null ) {
					mapXBasePkg.remove( keepObj.getPKey() );
					if( mapXBasePkg.size() <= 0 ) {
						indexByXBasePkg.remove( keyXBasePkg );
					}
				}
			}

			if( indexByXSubPkg != null ) {
				IGiKbGenFileByXSubPkgKey keyXSubPkg =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXSubPkgKey();
				keyXSubPkg.setOptionalSubPackageTenantId( keepObj.getOptionalSubPackageTenantId() );
				keyXSubPkg.setOptionalSubPackageGelCacheId( keepObj.getOptionalSubPackageGelCacheId() );
				keyXSubPkg.setOptionalSubPackageGelId( keepObj.getOptionalSubPackageGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXSubPkg = indexByXSubPkg.get( keyXSubPkg );
				if( mapXSubPkg != null ) {
					mapXSubPkg.remove( keepObj.getPKey() );
					if( mapXSubPkg.size() <= 0 ) {
						indexByXSubPkg.remove( keyXSubPkg );
					}
				}
			}

			if( indexByXExpClsName != null ) {
				IGiKbGenFileByXExpClsNameKey keyXExpClsName =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpClsNameKey();
				keyXExpClsName.setOptionalExpansionClassNameTenantId( keepObj.getOptionalExpansionClassNameTenantId() );
				keyXExpClsName.setOptionalExpansionClassNameGelCacheId( keepObj.getOptionalExpansionClassNameGelCacheId() );
				keyXExpClsName.setOptionalExpansionClassNameGelId( keepObj.getOptionalExpansionClassNameGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXExpClsName = indexByXExpClsName.get( keyXExpClsName );
				if( mapXExpClsName != null ) {
					mapXExpClsName.remove( keepObj.getPKey() );
					if( mapXExpClsName.size() <= 0 ) {
						indexByXExpClsName.remove( keyXExpClsName );
					}
				}
			}

			if( indexByXExpKeyName != null ) {
				IGiKbGenFileByXExpKeyNameKey keyXExpKeyName =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpKeyNameKey();
				keyXExpKeyName.setOptionalExpansionKeyNameTenantId( keepObj.getOptionalExpansionKeyNameTenantId() );
				keyXExpKeyName.setOptionalExpansionKeyNameGelCacheId( keepObj.getOptionalExpansionKeyNameGelCacheId() );
				keyXExpKeyName.setOptionalExpansionKeyNameGelId( keepObj.getOptionalExpansionKeyNameGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXExpKeyName = indexByXExpKeyName.get( keyXExpKeyName );
				if( mapXExpKeyName != null ) {
					mapXExpKeyName.remove( keepObj.getPKey() );
					if( mapXExpKeyName.size() <= 0 ) {
						indexByXExpKeyName.remove( keyXExpKeyName );
					}
				}
			}

			if( indexByXExpFileName != null ) {
				IGiKbGenFileByXExpFileNameKey keyXExpFileName =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpFileNameKey();
				keyXExpFileName.setOptionalExpansionFileNameTenantId( keepObj.getOptionalExpansionFileNameTenantId() );
				keyXExpFileName.setOptionalExpansionFileNameGelCacheId( keepObj.getOptionalExpansionFileNameGelCacheId() );
				keyXExpFileName.setOptionalExpansionFileNameGelId( keepObj.getOptionalExpansionFileNameGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXExpFileName = indexByXExpFileName.get( keyXExpFileName );
				if( mapXExpFileName != null ) {
					mapXExpFileName.remove( keepObj.getPKey() );
					if( mapXExpFileName.size() <= 0 ) {
						indexByXExpFileName.remove( keyXExpFileName );
					}
				}
			}
			// Keep passing the new object because it's the one with the record
			// that the base table needs to copy to the existing object from
			// the cache.
			keepObj = (IGiKbGenFileObj)schema.getGenRuleTableObj().realiseGenRule( Obj );

			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGenItemByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					mapCartIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					mapRuleTypeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					mapToolSetIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					mapScopeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
				if( mapGenDefIdx != null ) {
					mapGenDefIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByAltIdx != null ) {
				IGiKbGenItemByAltIdxKey keyAltIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
				keyAltIdx.setRequiredName( keepObj.getRequiredName() );
				keyAltIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				keyAltIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				keyAltIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				indexByAltIdx.put( keyAltIdx, keepObj );
			}

			if( indexByGelExecIdx != null ) {
				IGiKbGenItemByGelExecIdxKey keyGelExecIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
				keyGelExecIdx.setOptionalGelExecutableTenantId( keepObj.getOptionalGelExecutableTenantId() );
				keyGelExecIdx.setOptionalGelExecutableGelCacheId( keepObj.getOptionalGelExecutableGelCacheId() );
				keyGelExecIdx.setOptionalGelExecutableId( keepObj.getOptionalGelExecutableId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
				if( mapGelExecIdx != null ) {
					mapGelExecIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByProbeIdx != null ) {
				IGiKbGenItemByProbeIdxKey keyProbeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
				keyProbeIdx.setOptionalProbeTenantId( keepObj.getOptionalProbeTenantId() );
				keyProbeIdx.setOptionalProbeCartridgeId( keepObj.getOptionalProbeCartridgeId() );
				keyProbeIdx.setOptionalProbeGenItemId( keepObj.getOptionalProbeGenItemId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
				if( mapProbeIdx != null ) {
					mapProbeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByBodyIdx != null ) {
				IGiKbGenRuleByBodyIdxKey keyBodyIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenRule().newByBodyIdxKey();
				keyBodyIdx.setOptionalBodyTenantId( keepObj.getOptionalBodyTenantId() );
				keyBodyIdx.setOptionalBodyGelCacheId( keepObj.getOptionalBodyGelCacheId() );
				keyBodyIdx.setOptionalBodyGelId( keepObj.getOptionalBodyGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapBodyIdx = indexByBodyIdx.get( keyBodyIdx );
				if( mapBodyIdx != null ) {
					mapBodyIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByXSrcBundle != null ) {
				IGiKbGenFileByXSrcBundleKey keyXSrcBundle =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXSrcBundleKey();
				keyXSrcBundle.setOptionalSourceBundleTenantId( keepObj.getOptionalSourceBundleTenantId() );
				keyXSrcBundle.setOptionalSourceBundleGelCacheId( keepObj.getOptionalSourceBundleGelCacheId() );
				keyXSrcBundle.setOptionalSourceBundleGelId( keepObj.getOptionalSourceBundleGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXSrcBundle = indexByXSrcBundle.get( keyXSrcBundle );
				if( mapXSrcBundle != null ) {
					mapXSrcBundle.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByXModName != null ) {
				IGiKbGenFileByXModNameKey keyXModName =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXModNameKey();
				keyXModName.setOptionalModuleNameTenantId( keepObj.getOptionalModuleNameTenantId() );
				keyXModName.setOptionalModuleNameGelCacheId( keepObj.getOptionalModuleNameGelCacheId() );
				keyXModName.setOptionalModuleNameGelId( keepObj.getOptionalModuleNameGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXModName = indexByXModName.get( keyXModName );
				if( mapXModName != null ) {
					mapXModName.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByXBasePkg != null ) {
				IGiKbGenFileByXBasePkgKey keyXBasePkg =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXBasePkgKey();
				keyXBasePkg.setOptionalBasePackageTenantId( keepObj.getOptionalBasePackageTenantId() );
				keyXBasePkg.setOptionalBasePackageGelCacheId( keepObj.getOptionalBasePackageGelCacheId() );
				keyXBasePkg.setOptionalBasePackageGelId( keepObj.getOptionalBasePackageGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXBasePkg = indexByXBasePkg.get( keyXBasePkg );
				if( mapXBasePkg != null ) {
					mapXBasePkg.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByXSubPkg != null ) {
				IGiKbGenFileByXSubPkgKey keyXSubPkg =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXSubPkgKey();
				keyXSubPkg.setOptionalSubPackageTenantId( keepObj.getOptionalSubPackageTenantId() );
				keyXSubPkg.setOptionalSubPackageGelCacheId( keepObj.getOptionalSubPackageGelCacheId() );
				keyXSubPkg.setOptionalSubPackageGelId( keepObj.getOptionalSubPackageGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXSubPkg = indexByXSubPkg.get( keyXSubPkg );
				if( mapXSubPkg != null ) {
					mapXSubPkg.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByXExpClsName != null ) {
				IGiKbGenFileByXExpClsNameKey keyXExpClsName =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpClsNameKey();
				keyXExpClsName.setOptionalExpansionClassNameTenantId( keepObj.getOptionalExpansionClassNameTenantId() );
				keyXExpClsName.setOptionalExpansionClassNameGelCacheId( keepObj.getOptionalExpansionClassNameGelCacheId() );
				keyXExpClsName.setOptionalExpansionClassNameGelId( keepObj.getOptionalExpansionClassNameGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXExpClsName = indexByXExpClsName.get( keyXExpClsName );
				if( mapXExpClsName != null ) {
					mapXExpClsName.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByXExpKeyName != null ) {
				IGiKbGenFileByXExpKeyNameKey keyXExpKeyName =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpKeyNameKey();
				keyXExpKeyName.setOptionalExpansionKeyNameTenantId( keepObj.getOptionalExpansionKeyNameTenantId() );
				keyXExpKeyName.setOptionalExpansionKeyNameGelCacheId( keepObj.getOptionalExpansionKeyNameGelCacheId() );
				keyXExpKeyName.setOptionalExpansionKeyNameGelId( keepObj.getOptionalExpansionKeyNameGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXExpKeyName = indexByXExpKeyName.get( keyXExpKeyName );
				if( mapXExpKeyName != null ) {
					mapXExpKeyName.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByXExpFileName != null ) {
				IGiKbGenFileByXExpFileNameKey keyXExpFileName =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpFileNameKey();
				keyXExpFileName.setOptionalExpansionFileNameTenantId( keepObj.getOptionalExpansionFileNameTenantId() );
				keyXExpFileName.setOptionalExpansionFileNameGelCacheId( keepObj.getOptionalExpansionFileNameGelCacheId() );
				keyXExpFileName.setOptionalExpansionFileNameGelId( keepObj.getOptionalExpansionFileNameGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXExpFileName = indexByXExpFileName.get( keyXExpFileName );
				if( mapXExpFileName != null ) {
					mapXExpFileName.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGenFile != null ) {
				allGenFile.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj = (IGiKbGenFileObj)schema.getGenRuleTableObj().realiseGenRule( keepObj );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGenFile != null ) {
				allGenFile.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGenItemByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					mapCartIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					mapRuleTypeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					mapToolSetIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					mapScopeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
				if( mapGenDefIdx != null ) {
					mapGenDefIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByAltIdx != null ) {
				IGiKbGenItemByAltIdxKey keyAltIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
				keyAltIdx.setRequiredName( keepObj.getRequiredName() );
				keyAltIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				keyAltIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				keyAltIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				indexByAltIdx.put( keyAltIdx, keepObj );
			}

			if( indexByGelExecIdx != null ) {
				IGiKbGenItemByGelExecIdxKey keyGelExecIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
				keyGelExecIdx.setOptionalGelExecutableTenantId( keepObj.getOptionalGelExecutableTenantId() );
				keyGelExecIdx.setOptionalGelExecutableGelCacheId( keepObj.getOptionalGelExecutableGelCacheId() );
				keyGelExecIdx.setOptionalGelExecutableId( keepObj.getOptionalGelExecutableId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
				if( mapGelExecIdx != null ) {
					mapGelExecIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByProbeIdx != null ) {
				IGiKbGenItemByProbeIdxKey keyProbeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
				keyProbeIdx.setOptionalProbeTenantId( keepObj.getOptionalProbeTenantId() );
				keyProbeIdx.setOptionalProbeCartridgeId( keepObj.getOptionalProbeCartridgeId() );
				keyProbeIdx.setOptionalProbeGenItemId( keepObj.getOptionalProbeGenItemId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
				if( mapProbeIdx != null ) {
					mapProbeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByBodyIdx != null ) {
				IGiKbGenRuleByBodyIdxKey keyBodyIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenRule().newByBodyIdxKey();
				keyBodyIdx.setOptionalBodyTenantId( keepObj.getOptionalBodyTenantId() );
				keyBodyIdx.setOptionalBodyGelCacheId( keepObj.getOptionalBodyGelCacheId() );
				keyBodyIdx.setOptionalBodyGelId( keepObj.getOptionalBodyGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapBodyIdx = indexByBodyIdx.get( keyBodyIdx );
				if( mapBodyIdx != null ) {
					mapBodyIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByXSrcBundle != null ) {
				IGiKbGenFileByXSrcBundleKey keyXSrcBundle =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXSrcBundleKey();
				keyXSrcBundle.setOptionalSourceBundleTenantId( keepObj.getOptionalSourceBundleTenantId() );
				keyXSrcBundle.setOptionalSourceBundleGelCacheId( keepObj.getOptionalSourceBundleGelCacheId() );
				keyXSrcBundle.setOptionalSourceBundleGelId( keepObj.getOptionalSourceBundleGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXSrcBundle = indexByXSrcBundle.get( keyXSrcBundle );
				if( mapXSrcBundle != null ) {
					mapXSrcBundle.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByXModName != null ) {
				IGiKbGenFileByXModNameKey keyXModName =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXModNameKey();
				keyXModName.setOptionalModuleNameTenantId( keepObj.getOptionalModuleNameTenantId() );
				keyXModName.setOptionalModuleNameGelCacheId( keepObj.getOptionalModuleNameGelCacheId() );
				keyXModName.setOptionalModuleNameGelId( keepObj.getOptionalModuleNameGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXModName = indexByXModName.get( keyXModName );
				if( mapXModName != null ) {
					mapXModName.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByXBasePkg != null ) {
				IGiKbGenFileByXBasePkgKey keyXBasePkg =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXBasePkgKey();
				keyXBasePkg.setOptionalBasePackageTenantId( keepObj.getOptionalBasePackageTenantId() );
				keyXBasePkg.setOptionalBasePackageGelCacheId( keepObj.getOptionalBasePackageGelCacheId() );
				keyXBasePkg.setOptionalBasePackageGelId( keepObj.getOptionalBasePackageGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXBasePkg = indexByXBasePkg.get( keyXBasePkg );
				if( mapXBasePkg != null ) {
					mapXBasePkg.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByXSubPkg != null ) {
				IGiKbGenFileByXSubPkgKey keyXSubPkg =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXSubPkgKey();
				keyXSubPkg.setOptionalSubPackageTenantId( keepObj.getOptionalSubPackageTenantId() );
				keyXSubPkg.setOptionalSubPackageGelCacheId( keepObj.getOptionalSubPackageGelCacheId() );
				keyXSubPkg.setOptionalSubPackageGelId( keepObj.getOptionalSubPackageGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXSubPkg = indexByXSubPkg.get( keyXSubPkg );
				if( mapXSubPkg != null ) {
					mapXSubPkg.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByXExpClsName != null ) {
				IGiKbGenFileByXExpClsNameKey keyXExpClsName =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpClsNameKey();
				keyXExpClsName.setOptionalExpansionClassNameTenantId( keepObj.getOptionalExpansionClassNameTenantId() );
				keyXExpClsName.setOptionalExpansionClassNameGelCacheId( keepObj.getOptionalExpansionClassNameGelCacheId() );
				keyXExpClsName.setOptionalExpansionClassNameGelId( keepObj.getOptionalExpansionClassNameGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXExpClsName = indexByXExpClsName.get( keyXExpClsName );
				if( mapXExpClsName != null ) {
					mapXExpClsName.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByXExpKeyName != null ) {
				IGiKbGenFileByXExpKeyNameKey keyXExpKeyName =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpKeyNameKey();
				keyXExpKeyName.setOptionalExpansionKeyNameTenantId( keepObj.getOptionalExpansionKeyNameTenantId() );
				keyXExpKeyName.setOptionalExpansionKeyNameGelCacheId( keepObj.getOptionalExpansionKeyNameGelCacheId() );
				keyXExpKeyName.setOptionalExpansionKeyNameGelId( keepObj.getOptionalExpansionKeyNameGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXExpKeyName = indexByXExpKeyName.get( keyXExpKeyName );
				if( mapXExpKeyName != null ) {
					mapXExpKeyName.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByXExpFileName != null ) {
				IGiKbGenFileByXExpFileNameKey keyXExpFileName =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpFileNameKey();
				keyXExpFileName.setOptionalExpansionFileNameTenantId( keepObj.getOptionalExpansionFileNameTenantId() );
				keyXExpFileName.setOptionalExpansionFileNameGelCacheId( keepObj.getOptionalExpansionFileNameGelCacheId() );
				keyXExpFileName.setOptionalExpansionFileNameGelId( keepObj.getOptionalExpansionFileNameGelId() );
				Map<IGiKbGenItemPKey, IGiKbGenFileObj > mapXExpFileName = indexByXExpFileName.get( keyXExpFileName );
				if( mapXExpFileName != null ) {
					mapXExpFileName.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGenFileObj createGenFile( IGiKbGenFileObj Obj ) {
		IGiKbGenFileObj obj = Obj;
		IGiKbGenFile rec = obj.getGenFileRec();
		schema.getGiKbBackingStore().getTableGenFile().createGenFile(
			null,
			rec );
		obj.copyRecToPKey();
		if( obj.getClassCode() == runtimeClassCode ) {
			obj = (IGiKbGenFileObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGenFileObj readGenFile( IGiKbGenItemPKey pkey ) {
		return( readGenFile( pkey, false ) );
	}

	@Override
	public IGiKbGenFileObj readGenFile( IGiKbGenItemPKey pkey, boolean forceRead ) {
		IGiKbGenFileObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGenFile readRec = schema.getGiKbBackingStore().getTableGenFile().readDerivedByItemIdIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredCartridgeId(),
						pkey.getRequiredItemId() );
			if( readRec != null ) {
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( readRec.getClassCode() );
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGenFileObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGenFileObj readGenFile( long TenantId,
		long CartridgeId,
		long ItemId ) {
		return( readGenFile( TenantId,
			CartridgeId,
			ItemId, false ) );
	}

	@Override
	public IGiKbGenFileObj readGenFile( long TenantId,
		long CartridgeId,
		long ItemId, boolean forceRead ) {
		IGiKbGenFileObj obj = null;
		IGiKbGenFile readRec = schema.getGiKbBackingStore().getTableGenFile().readDerivedByItemIdIdx( null,
			TenantId,
			CartridgeId,
			ItemId );
		if( readRec != null ) {
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( readRec.getClassCode() );
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGenFileObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGenFileObj readCachedGenFile( IGiKbGenItemPKey pkey ) {
		IGiKbGenFileObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGenFile( IGiKbGenFileObj obj )
	{
		final String S_ProcName = "GiKbGenFileTableObj.reallyDeepDisposeGenFile() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGenItemPKey pkey = obj.getPKey();
		IGiKbGenFileObj existing = readCachedGenFile( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbGenFileByXSrcBundleKey keyXSrcBundle = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXSrcBundleKey();
		keyXSrcBundle.setOptionalSourceBundleTenantId( existing.getOptionalSourceBundleTenantId() );
		keyXSrcBundle.setOptionalSourceBundleGelCacheId( existing.getOptionalSourceBundleGelCacheId() );
		keyXSrcBundle.setOptionalSourceBundleGelId( existing.getOptionalSourceBundleGelId() );

		IGiKbGenFileByXModNameKey keyXModName = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXModNameKey();
		keyXModName.setOptionalModuleNameTenantId( existing.getOptionalModuleNameTenantId() );
		keyXModName.setOptionalModuleNameGelCacheId( existing.getOptionalModuleNameGelCacheId() );
		keyXModName.setOptionalModuleNameGelId( existing.getOptionalModuleNameGelId() );

		IGiKbGenFileByXBasePkgKey keyXBasePkg = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXBasePkgKey();
		keyXBasePkg.setOptionalBasePackageTenantId( existing.getOptionalBasePackageTenantId() );
		keyXBasePkg.setOptionalBasePackageGelCacheId( existing.getOptionalBasePackageGelCacheId() );
		keyXBasePkg.setOptionalBasePackageGelId( existing.getOptionalBasePackageGelId() );

		IGiKbGenFileByXSubPkgKey keyXSubPkg = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXSubPkgKey();
		keyXSubPkg.setOptionalSubPackageTenantId( existing.getOptionalSubPackageTenantId() );
		keyXSubPkg.setOptionalSubPackageGelCacheId( existing.getOptionalSubPackageGelCacheId() );
		keyXSubPkg.setOptionalSubPackageGelId( existing.getOptionalSubPackageGelId() );

		IGiKbGenFileByXExpClsNameKey keyXExpClsName = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpClsNameKey();
		keyXExpClsName.setOptionalExpansionClassNameTenantId( existing.getOptionalExpansionClassNameTenantId() );
		keyXExpClsName.setOptionalExpansionClassNameGelCacheId( existing.getOptionalExpansionClassNameGelCacheId() );
		keyXExpClsName.setOptionalExpansionClassNameGelId( existing.getOptionalExpansionClassNameGelId() );

		IGiKbGenFileByXExpKeyNameKey keyXExpKeyName = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpKeyNameKey();
		keyXExpKeyName.setOptionalExpansionKeyNameTenantId( existing.getOptionalExpansionKeyNameTenantId() );
		keyXExpKeyName.setOptionalExpansionKeyNameGelCacheId( existing.getOptionalExpansionKeyNameGelCacheId() );
		keyXExpKeyName.setOptionalExpansionKeyNameGelId( existing.getOptionalExpansionKeyNameGelId() );

		IGiKbGenFileByXExpFileNameKey keyXExpFileName = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpFileNameKey();
		keyXExpFileName.setOptionalExpansionFileNameTenantId( existing.getOptionalExpansionFileNameTenantId() );
		keyXExpFileName.setOptionalExpansionFileNameGelCacheId( existing.getOptionalExpansionFileNameGelCacheId() );
		keyXExpFileName.setOptionalExpansionFileNameGelId( existing.getOptionalExpansionFileNameGelId() );


		schema.getGelExecutableTableObj().deepDisposeGelExecutableByPIdx( existing.getOptionalSourceBundleTenantId(),
						existing.getOptionalSourceBundleGelCacheId(),
						existing.getOptionalSourceBundleGelId() );
		schema.getGelExecutableTableObj().deepDisposeGelExecutableByPIdx( existing.getOptionalBasePackageTenantId(),
						existing.getOptionalBasePackageGelCacheId(),
						existing.getOptionalBasePackageGelId() );
		schema.getGelExecutableTableObj().deepDisposeGelExecutableByPIdx( existing.getOptionalModuleNameTenantId(),
						existing.getOptionalModuleNameGelCacheId(),
						existing.getOptionalModuleNameGelId() );
		schema.getGelExecutableTableObj().deepDisposeGelExecutableByPIdx( existing.getOptionalSubPackageTenantId(),
						existing.getOptionalSubPackageGelCacheId(),
						existing.getOptionalSubPackageGelId() );
		schema.getGelExecutableTableObj().deepDisposeGelExecutableByPIdx( existing.getOptionalExpansionClassNameTenantId(),
						existing.getOptionalExpansionClassNameGelCacheId(),
						existing.getOptionalExpansionClassNameGelId() );
		schema.getGelExecutableTableObj().deepDisposeGelExecutableByPIdx( existing.getOptionalExpansionKeyNameTenantId(),
						existing.getOptionalExpansionKeyNameGelCacheId(),
						existing.getOptionalExpansionKeyNameGelId() );
		schema.getGelExecutableTableObj().deepDisposeGelExecutableByPIdx( existing.getOptionalExpansionFileNameTenantId(),
						existing.getOptionalExpansionFileNameGelCacheId(),
						existing.getOptionalExpansionFileNameGelId() );
		schema.getGelExecutableTableObj().deepDisposeGelExecutableByPIdx( existing.getOptionalBodyTenantId(),
						existing.getOptionalBodyGelCacheId(),
						existing.getOptionalBodyGelId() );
		schema.getGelExecutableTableObj().deepDisposeGelExecutableByPIdx( existing.getOptionalGelExecutableTenantId(),
						existing.getOptionalGelExecutableGelCacheId(),
						existing.getOptionalGelExecutableId() );

		if( indexByXSrcBundle != null ) {
			if( indexByXSrcBundle.containsKey( keyXSrcBundle ) ) {
				indexByXSrcBundle.get( keyXSrcBundle ).remove( pkey );
				if( indexByXSrcBundle.get( keyXSrcBundle ).size() <= 0 ) {
					indexByXSrcBundle.remove( keyXSrcBundle );
				}
			}
		}

		if( indexByXModName != null ) {
			if( indexByXModName.containsKey( keyXModName ) ) {
				indexByXModName.get( keyXModName ).remove( pkey );
				if( indexByXModName.get( keyXModName ).size() <= 0 ) {
					indexByXModName.remove( keyXModName );
				}
			}
		}

		if( indexByXBasePkg != null ) {
			if( indexByXBasePkg.containsKey( keyXBasePkg ) ) {
				indexByXBasePkg.get( keyXBasePkg ).remove( pkey );
				if( indexByXBasePkg.get( keyXBasePkg ).size() <= 0 ) {
					indexByXBasePkg.remove( keyXBasePkg );
				}
			}
		}

		if( indexByXSubPkg != null ) {
			if( indexByXSubPkg.containsKey( keyXSubPkg ) ) {
				indexByXSubPkg.get( keyXSubPkg ).remove( pkey );
				if( indexByXSubPkg.get( keyXSubPkg ).size() <= 0 ) {
					indexByXSubPkg.remove( keyXSubPkg );
				}
			}
		}

		if( indexByXExpClsName != null ) {
			if( indexByXExpClsName.containsKey( keyXExpClsName ) ) {
				indexByXExpClsName.get( keyXExpClsName ).remove( pkey );
				if( indexByXExpClsName.get( keyXExpClsName ).size() <= 0 ) {
					indexByXExpClsName.remove( keyXExpClsName );
				}
			}
		}

		if( indexByXExpKeyName != null ) {
			if( indexByXExpKeyName.containsKey( keyXExpKeyName ) ) {
				indexByXExpKeyName.get( keyXExpKeyName ).remove( pkey );
				if( indexByXExpKeyName.get( keyXExpKeyName ).size() <= 0 ) {
					indexByXExpKeyName.remove( keyXExpKeyName );
				}
			}
		}

		if( indexByXExpFileName != null ) {
			if( indexByXExpFileName.containsKey( keyXExpFileName ) ) {
				indexByXExpFileName.get( keyXExpFileName ).remove( pkey );
				if( indexByXExpFileName.get( keyXExpFileName ).size() <= 0 ) {
					indexByXExpFileName.remove( keyXExpFileName );
				}
			}
		}


		schema.getGenRuleTableObj().reallyDeepDisposeGenRule( obj );
	}
	@Override
	public void deepDisposeGenFile( IGiKbGenItemPKey pkey ) {
		IGiKbGenFileObj obj = readCachedGenFile( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGenFileObj lockGenFile( IGiKbGenItemPKey pkey ) {
		IGiKbGenFileObj locked = null;
		IGiKbGenFile lockRec = schema.getGiKbBackingStore().getTableGenFile().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( lockRec.getClassCode() );
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGenFileObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGenFile", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGenFileObj> readAllGenFile() {
		return( readAllGenFile( false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readAllGenFile( boolean forceRead ) {
		final String S_ProcName = "readAllGenFile";
		if( ( allGenFile == null ) || forceRead ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> map = new HashMap<IGiKbGenItemPKey,IGiKbGenFileObj>();
			allGenFile = map;
			IGiKbGenFile[] recList = schema.getGiKbBackingStore().getTableGenFile().readAllDerived( null );
			IGiKbGenFile rec;
			IGiKbGenFileObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
			}
		}
		int len = allGenFile.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = allGenFile.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedAllGenFile() {
		final String S_ProcName = "readCachedAllGenFile";
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( allGenFile != null ) {
			int len = allGenFile.size();
			IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
			Iterator<IGiKbGenFileObj> valIter = allGenFile.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFArgumentOverflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
			}
			for( idx = 0; idx < len; idx ++ ) {
				arrayList.add( arr[idx] );
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbGenFileObj readGenFileByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		return( readGenFileByItemIdIdx( TenantId,
			CartridgeId,
			ItemId,
			false ) );
	}

	@Override
	public IGiKbGenFileObj readGenFileByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId, boolean forceRead )
	{
		IGiKbGenItemPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		IGiKbGenFileObj obj = readGenFile( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByTenantIdx( long TenantId )
	{
		return( readGenFileByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByTenantIdx";
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGenItemByTenantIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByCartIdx( long TenantId,
		long CartridgeId )
	{
		return( readGenFileByCartIdx( TenantId,
			CartridgeId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByCartIdx( long TenantId,
		long CartridgeId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByCartIdx";
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByCartIdx == null ) {
			indexByCartIdx = new HashMap< IGiKbGenItemByCartIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByCartIdx.containsKey( key ) ) {
			dict = indexByCartIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByCartIdx( null,
				TenantId,
				CartridgeId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByCartIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByRuleTypeIdx( short RuleTypeId )
	{
		return( readGenFileByRuleTypeIdx( RuleTypeId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByRuleTypeIdx( short RuleTypeId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByRuleTypeIdx";
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByRuleTypeIdx == null ) {
			indexByRuleTypeIdx = new HashMap< IGiKbGenItemByRuleTypeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByRuleTypeIdx.containsKey( key ) ) {
			dict = indexByRuleTypeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByRuleTypeIdx( null,
				RuleTypeId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByRuleTypeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByToolSetIdx( short ToolSetId )
	{
		return( readGenFileByToolSetIdx( ToolSetId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByToolSetIdx( short ToolSetId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByToolSetIdx";
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByToolSetIdx == null ) {
			indexByToolSetIdx = new HashMap< IGiKbGenItemByToolSetIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByToolSetIdx.containsKey( key ) ) {
			dict = indexByToolSetIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByToolSetIdx( null,
				ToolSetId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByToolSetIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByScopeIdx( Short ScopeDefId )
	{
		return( readGenFileByScopeIdx( ScopeDefId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByScopeIdx( Short ScopeDefId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByScopeIdx";
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByScopeIdx == null ) {
			indexByScopeIdx = new HashMap< IGiKbGenItemByScopeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByScopeIdx.containsKey( key ) ) {
			dict = indexByScopeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByScopeIdx( null,
				ScopeDefId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByScopeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByGenDefIdx( short GenDefId )
	{
		return( readGenFileByGenDefIdx( GenDefId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByGenDefIdx( short GenDefId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByGenDefIdx";
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByGenDefIdx == null ) {
			indexByGenDefIdx = new HashMap< IGiKbGenItemByGenDefIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByGenDefIdx.containsKey( key ) ) {
			dict = indexByGenDefIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByGenDefIdx( null,
				GenDefId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGenDefIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGenFileObj readGenFileByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		return( readGenFileByAltIdx( Name,
			ToolSetId,
			ScopeDefId,
			GenDefId,
			false ) );
	}

	@Override
	public IGiKbGenFileObj readGenFileByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId, boolean forceRead )
	{
		if( indexByAltIdx == null ) {
			indexByAltIdx = new HashMap< IGiKbGenItemByAltIdxKey,
				IGiKbGenFileObj >();
		}
		IGiKbGenItemByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( Name );
		key.setRequiredToolSetId( ToolSetId );
		key.setOptionalScopeDefId( ScopeDefId );
		key.setRequiredGenDefId( GenDefId );
		IGiKbGenFileObj obj = null;
		if( ( ! forceRead ) && indexByAltIdx.containsKey( key ) ) {
			obj = indexByAltIdx.get( key );
		}
		else {
			IGiKbGenItem rec = schema.getGiKbBackingStore().getTableGenItem().readDerivedByAltIdx( null,
				Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
			if( rec != null ) {
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbGenFileObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		return( readGenFileByGelExecIdx( GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByGelExecIdx";
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByGelExecIdx == null ) {
			indexByGelExecIdx = new HashMap< IGiKbGenItemByGelExecIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByGelExecIdx.containsKey( key ) ) {
			dict = indexByGelExecIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGelExecIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		return( readGenFileByProbeIdx( ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByProbeIdx";
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByProbeIdx == null ) {
			indexByProbeIdx = new HashMap< IGiKbGenItemByProbeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByProbeIdx.containsKey( key ) ) {
			dict = indexByProbeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByProbeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		return( readGenFileByBodyIdx( BodyTenantId,
			BodyGelCacheId,
			BodyGelId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByBodyIdx";
		IGiKbGenRuleByBodyIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenRule().newByBodyIdxKey();
		key.setOptionalBodyTenantId( BodyTenantId );
		key.setOptionalBodyGelCacheId( BodyGelCacheId );
		key.setOptionalBodyGelId( BodyGelId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByBodyIdx == null ) {
			indexByBodyIdx = new HashMap< IGiKbGenRuleByBodyIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByBodyIdx.containsKey( key ) ) {
			dict = indexByBodyIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenRuleObj obj;
			IGiKbGenRule[] recList = schema.getGiKbBackingStore().getTableGenRule().readDerivedByBodyIdx( null,
				BodyTenantId,
				BodyGelCacheId,
				BodyGelId );
			IGiKbGenRule rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByBodyIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByXSrcBundle( Long SourceBundleTenantId,
		Long SourceBundleGelCacheId,
		Long SourceBundleGelId )
	{
		return( readGenFileByXSrcBundle( SourceBundleTenantId,
			SourceBundleGelCacheId,
			SourceBundleGelId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByXSrcBundle( Long SourceBundleTenantId,
		Long SourceBundleGelCacheId,
		Long SourceBundleGelId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByXSrcBundle";
		IGiKbGenFileByXSrcBundleKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXSrcBundleKey();
		key.setOptionalSourceBundleTenantId( SourceBundleTenantId );
		key.setOptionalSourceBundleGelCacheId( SourceBundleGelCacheId );
		key.setOptionalSourceBundleGelId( SourceBundleGelId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByXSrcBundle == null ) {
			indexByXSrcBundle = new HashMap< IGiKbGenFileByXSrcBundleKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByXSrcBundle.containsKey( key ) ) {
			dict = indexByXSrcBundle.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenFileObj obj;
			IGiKbGenFile[] recList = schema.getGiKbBackingStore().getTableGenFile().readDerivedByXSrcBundle( null,
				SourceBundleTenantId,
				SourceBundleGelCacheId,
				SourceBundleGelId );
			IGiKbGenFile rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByXSrcBundle.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByXModName( Long ModuleNameTenantId,
		Long ModuleNameGelCacheId,
		Long ModuleNameGelId )
	{
		return( readGenFileByXModName( ModuleNameTenantId,
			ModuleNameGelCacheId,
			ModuleNameGelId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByXModName( Long ModuleNameTenantId,
		Long ModuleNameGelCacheId,
		Long ModuleNameGelId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByXModName";
		IGiKbGenFileByXModNameKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXModNameKey();
		key.setOptionalModuleNameTenantId( ModuleNameTenantId );
		key.setOptionalModuleNameGelCacheId( ModuleNameGelCacheId );
		key.setOptionalModuleNameGelId( ModuleNameGelId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByXModName == null ) {
			indexByXModName = new HashMap< IGiKbGenFileByXModNameKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByXModName.containsKey( key ) ) {
			dict = indexByXModName.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenFileObj obj;
			IGiKbGenFile[] recList = schema.getGiKbBackingStore().getTableGenFile().readDerivedByXModName( null,
				ModuleNameTenantId,
				ModuleNameGelCacheId,
				ModuleNameGelId );
			IGiKbGenFile rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByXModName.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByXBasePkg( Long BasePackageTenantId,
		Long BasePackageGelCacheId,
		Long BasePackageGelId )
	{
		return( readGenFileByXBasePkg( BasePackageTenantId,
			BasePackageGelCacheId,
			BasePackageGelId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByXBasePkg( Long BasePackageTenantId,
		Long BasePackageGelCacheId,
		Long BasePackageGelId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByXBasePkg";
		IGiKbGenFileByXBasePkgKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXBasePkgKey();
		key.setOptionalBasePackageTenantId( BasePackageTenantId );
		key.setOptionalBasePackageGelCacheId( BasePackageGelCacheId );
		key.setOptionalBasePackageGelId( BasePackageGelId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByXBasePkg == null ) {
			indexByXBasePkg = new HashMap< IGiKbGenFileByXBasePkgKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByXBasePkg.containsKey( key ) ) {
			dict = indexByXBasePkg.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenFileObj obj;
			IGiKbGenFile[] recList = schema.getGiKbBackingStore().getTableGenFile().readDerivedByXBasePkg( null,
				BasePackageTenantId,
				BasePackageGelCacheId,
				BasePackageGelId );
			IGiKbGenFile rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByXBasePkg.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByXSubPkg( Long SubPackageTenantId,
		Long SubPackageGelCacheId,
		Long SubPackageGelId )
	{
		return( readGenFileByXSubPkg( SubPackageTenantId,
			SubPackageGelCacheId,
			SubPackageGelId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByXSubPkg( Long SubPackageTenantId,
		Long SubPackageGelCacheId,
		Long SubPackageGelId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByXSubPkg";
		IGiKbGenFileByXSubPkgKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXSubPkgKey();
		key.setOptionalSubPackageTenantId( SubPackageTenantId );
		key.setOptionalSubPackageGelCacheId( SubPackageGelCacheId );
		key.setOptionalSubPackageGelId( SubPackageGelId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByXSubPkg == null ) {
			indexByXSubPkg = new HashMap< IGiKbGenFileByXSubPkgKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByXSubPkg.containsKey( key ) ) {
			dict = indexByXSubPkg.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenFileObj obj;
			IGiKbGenFile[] recList = schema.getGiKbBackingStore().getTableGenFile().readDerivedByXSubPkg( null,
				SubPackageTenantId,
				SubPackageGelCacheId,
				SubPackageGelId );
			IGiKbGenFile rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByXSubPkg.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByXExpClsName( Long ExpansionClassNameTenantId,
		Long ExpansionClassNameGelCacheId,
		Long ExpansionClassNameGelId )
	{
		return( readGenFileByXExpClsName( ExpansionClassNameTenantId,
			ExpansionClassNameGelCacheId,
			ExpansionClassNameGelId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByXExpClsName( Long ExpansionClassNameTenantId,
		Long ExpansionClassNameGelCacheId,
		Long ExpansionClassNameGelId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByXExpClsName";
		IGiKbGenFileByXExpClsNameKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpClsNameKey();
		key.setOptionalExpansionClassNameTenantId( ExpansionClassNameTenantId );
		key.setOptionalExpansionClassNameGelCacheId( ExpansionClassNameGelCacheId );
		key.setOptionalExpansionClassNameGelId( ExpansionClassNameGelId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByXExpClsName == null ) {
			indexByXExpClsName = new HashMap< IGiKbGenFileByXExpClsNameKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByXExpClsName.containsKey( key ) ) {
			dict = indexByXExpClsName.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenFileObj obj;
			IGiKbGenFile[] recList = schema.getGiKbBackingStore().getTableGenFile().readDerivedByXExpClsName( null,
				ExpansionClassNameTenantId,
				ExpansionClassNameGelCacheId,
				ExpansionClassNameGelId );
			IGiKbGenFile rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByXExpClsName.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByXExpKeyName( Long ExpansionKeyNameTenantId,
		Long ExpansionKeyNameGelCacheId,
		Long ExpansionKeyNameGelId )
	{
		return( readGenFileByXExpKeyName( ExpansionKeyNameTenantId,
			ExpansionKeyNameGelCacheId,
			ExpansionKeyNameGelId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByXExpKeyName( Long ExpansionKeyNameTenantId,
		Long ExpansionKeyNameGelCacheId,
		Long ExpansionKeyNameGelId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByXExpKeyName";
		IGiKbGenFileByXExpKeyNameKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpKeyNameKey();
		key.setOptionalExpansionKeyNameTenantId( ExpansionKeyNameTenantId );
		key.setOptionalExpansionKeyNameGelCacheId( ExpansionKeyNameGelCacheId );
		key.setOptionalExpansionKeyNameGelId( ExpansionKeyNameGelId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByXExpKeyName == null ) {
			indexByXExpKeyName = new HashMap< IGiKbGenFileByXExpKeyNameKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByXExpKeyName.containsKey( key ) ) {
			dict = indexByXExpKeyName.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenFileObj obj;
			IGiKbGenFile[] recList = schema.getGiKbBackingStore().getTableGenFile().readDerivedByXExpKeyName( null,
				ExpansionKeyNameTenantId,
				ExpansionKeyNameGelCacheId,
				ExpansionKeyNameGelId );
			IGiKbGenFile rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByXExpKeyName.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByXExpFileName( Long ExpansionFileNameTenantId,
		Long ExpansionFileNameGelCacheId,
		Long ExpansionFileNameGelId )
	{
		return( readGenFileByXExpFileName( ExpansionFileNameTenantId,
			ExpansionFileNameGelCacheId,
			ExpansionFileNameGelId,
			false ) );
	}

	@Override
	public List<IGiKbGenFileObj> readGenFileByXExpFileName( Long ExpansionFileNameTenantId,
		Long ExpansionFileNameGelCacheId,
		Long ExpansionFileNameGelId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenFileByXExpFileName";
		IGiKbGenFileByXExpFileNameKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpFileNameKey();
		key.setOptionalExpansionFileNameTenantId( ExpansionFileNameTenantId );
		key.setOptionalExpansionFileNameGelCacheId( ExpansionFileNameGelCacheId );
		key.setOptionalExpansionFileNameGelId( ExpansionFileNameGelId );
		Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
		if( indexByXExpFileName == null ) {
			indexByXExpFileName = new HashMap< IGiKbGenFileByXExpFileNameKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( ( ! forceRead ) && indexByXExpFileName.containsKey( key ) ) {
			dict = indexByXExpFileName.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenFileObj>();
			IGiKbGenFileObj obj;
			IGiKbGenFile[] recList = schema.getGiKbBackingStore().getTableGenFile().readDerivedByXExpFileName( null,
				ExpansionFileNameTenantId,
				ExpansionFileNameGelCacheId,
				ExpansionFileNameGelId );
			IGiKbGenFile rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenFileObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenFileObj realised = (IGiKbGenFileObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByXExpFileName.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
		Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGenFileObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGenFileObj readCachedGenFileByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenFileObj obj = null;
		IGiKbGenItemPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		obj = readCachedGenFile( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGenFileByTenantIdx";
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByCartIdx( long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "readCachedGenFileByCartIdx";
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByCartIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByCartIdx.containsKey( key ) ) {
				dict = indexByCartIdx.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByRuleTypeIdx( short RuleTypeId )
	{
		final String S_ProcName = "readCachedGenFileByRuleTypeIdx";
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByRuleTypeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByRuleTypeIdx.containsKey( key ) ) {
				dict = indexByRuleTypeIdx.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByToolSetIdx( short ToolSetId )
	{
		final String S_ProcName = "readCachedGenFileByToolSetIdx";
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByToolSetIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByToolSetIdx.containsKey( key ) ) {
				dict = indexByToolSetIdx.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByScopeIdx( Short ScopeDefId )
	{
		final String S_ProcName = "readCachedGenFileByScopeIdx";
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByScopeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByScopeIdx.containsKey( key ) ) {
				dict = indexByScopeIdx.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByGenDefIdx( short GenDefId )
	{
		final String S_ProcName = "readCachedGenFileByGenDefIdx";
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByGenDefIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByGenDefIdx.containsKey( key ) ) {
				dict = indexByGenDefIdx.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbGenFileObj readCachedGenFileByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		IGiKbGenFileObj obj = null;
		IGiKbGenItemByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( Name );
		key.setRequiredToolSetId( ToolSetId );
		key.setOptionalScopeDefId( ScopeDefId );
		key.setRequiredGenDefId( GenDefId );
		if( indexByAltIdx != null ) {
			if( indexByAltIdx.containsKey( key ) ) {
				obj = indexByAltIdx.get( key );
			}
			else {
				Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getRec().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "readCachedGenFileByGelExecIdx";
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByGelExecIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByGelExecIdx.containsKey( key ) ) {
				dict = indexByGelExecIdx.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "readCachedGenFileByProbeIdx";
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByProbeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByProbeIdx.containsKey( key ) ) {
				dict = indexByProbeIdx.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		final String S_ProcName = "readCachedGenFileByBodyIdx";
		IGiKbGenRuleByBodyIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenRule().newByBodyIdxKey();
		key.setOptionalBodyTenantId( BodyTenantId );
		key.setOptionalBodyGelCacheId( BodyGelCacheId );
		key.setOptionalBodyGelId( BodyGelId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByBodyIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByBodyIdx.containsKey( key ) ) {
				dict = indexByBodyIdx.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByXSrcBundle( Long SourceBundleTenantId,
		Long SourceBundleGelCacheId,
		Long SourceBundleGelId )
	{
		final String S_ProcName = "readCachedGenFileByXSrcBundle";
		IGiKbGenFileByXSrcBundleKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXSrcBundleKey();
		key.setOptionalSourceBundleTenantId( SourceBundleTenantId );
		key.setOptionalSourceBundleGelCacheId( SourceBundleGelCacheId );
		key.setOptionalSourceBundleGelId( SourceBundleGelId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByXSrcBundle != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByXSrcBundle.containsKey( key ) ) {
				dict = indexByXSrcBundle.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByXModName( Long ModuleNameTenantId,
		Long ModuleNameGelCacheId,
		Long ModuleNameGelId )
	{
		final String S_ProcName = "readCachedGenFileByXModName";
		IGiKbGenFileByXModNameKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXModNameKey();
		key.setOptionalModuleNameTenantId( ModuleNameTenantId );
		key.setOptionalModuleNameGelCacheId( ModuleNameGelCacheId );
		key.setOptionalModuleNameGelId( ModuleNameGelId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByXModName != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByXModName.containsKey( key ) ) {
				dict = indexByXModName.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByXBasePkg( Long BasePackageTenantId,
		Long BasePackageGelCacheId,
		Long BasePackageGelId )
	{
		final String S_ProcName = "readCachedGenFileByXBasePkg";
		IGiKbGenFileByXBasePkgKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXBasePkgKey();
		key.setOptionalBasePackageTenantId( BasePackageTenantId );
		key.setOptionalBasePackageGelCacheId( BasePackageGelCacheId );
		key.setOptionalBasePackageGelId( BasePackageGelId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByXBasePkg != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByXBasePkg.containsKey( key ) ) {
				dict = indexByXBasePkg.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByXSubPkg( Long SubPackageTenantId,
		Long SubPackageGelCacheId,
		Long SubPackageGelId )
	{
		final String S_ProcName = "readCachedGenFileByXSubPkg";
		IGiKbGenFileByXSubPkgKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXSubPkgKey();
		key.setOptionalSubPackageTenantId( SubPackageTenantId );
		key.setOptionalSubPackageGelCacheId( SubPackageGelCacheId );
		key.setOptionalSubPackageGelId( SubPackageGelId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByXSubPkg != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByXSubPkg.containsKey( key ) ) {
				dict = indexByXSubPkg.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByXExpClsName( Long ExpansionClassNameTenantId,
		Long ExpansionClassNameGelCacheId,
		Long ExpansionClassNameGelId )
	{
		final String S_ProcName = "readCachedGenFileByXExpClsName";
		IGiKbGenFileByXExpClsNameKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpClsNameKey();
		key.setOptionalExpansionClassNameTenantId( ExpansionClassNameTenantId );
		key.setOptionalExpansionClassNameGelCacheId( ExpansionClassNameGelCacheId );
		key.setOptionalExpansionClassNameGelId( ExpansionClassNameGelId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByXExpClsName != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByXExpClsName.containsKey( key ) ) {
				dict = indexByXExpClsName.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByXExpKeyName( Long ExpansionKeyNameTenantId,
		Long ExpansionKeyNameGelCacheId,
		Long ExpansionKeyNameGelId )
	{
		final String S_ProcName = "readCachedGenFileByXExpKeyName";
		IGiKbGenFileByXExpKeyNameKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpKeyNameKey();
		key.setOptionalExpansionKeyNameTenantId( ExpansionKeyNameTenantId );
		key.setOptionalExpansionKeyNameGelCacheId( ExpansionKeyNameGelCacheId );
		key.setOptionalExpansionKeyNameGelId( ExpansionKeyNameGelId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByXExpKeyName != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByXExpKeyName.containsKey( key ) ) {
				dict = indexByXExpKeyName.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGenFileObj> readCachedGenFileByXExpFileName( Long ExpansionFileNameTenantId,
		Long ExpansionFileNameGelCacheId,
		Long ExpansionFileNameGelId )
	{
		final String S_ProcName = "readCachedGenFileByXExpFileName";
		IGiKbGenFileByXExpFileNameKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpFileNameKey();
		key.setOptionalExpansionFileNameTenantId( ExpansionFileNameTenantId );
		key.setOptionalExpansionFileNameGelCacheId( ExpansionFileNameGelCacheId );
		key.setOptionalExpansionFileNameGelId( ExpansionFileNameGelId );
		ArrayList<IGiKbGenFileObj> arrayList = new ArrayList<IGiKbGenFileObj>();
		if( indexByXExpFileName != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict;
			if( indexByXExpFileName.containsKey( key ) ) {
				dict = indexByXExpFileName.get( key );
				int len = dict.size();
				IGiKbGenFileObj arr[] = new IGiKbGenFileObj[len];
				Iterator<IGiKbGenFileObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IGiKbGenFileObj obj;
			Iterator<IGiKbGenFileObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenFileObj> cmp = new Comparator<IGiKbGenFileObj>() {
			@Override
			public int compare( IGiKbGenFileObj lhs, IGiKbGenFileObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					IGiKbGenItemPKey lhsPKey = lhs.getPKey();
					IGiKbGenItemPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public void deepDisposeGenFileByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenFileObj obj = readCachedGenFileByItemIdIdx( TenantId,
				CartridgeId,
				ItemId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGenFileByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGenFileByTenantIdx";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByCartIdx( long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "deepDisposeGenFileByCartIdx";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByCartIdx( TenantId,
				CartridgeId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByRuleTypeIdx( short RuleTypeId )
	{
		final String S_ProcName = "deepDisposeGenFileByRuleTypeIdx";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByRuleTypeIdx( RuleTypeId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByToolSetIdx( short ToolSetId )
	{
		final String S_ProcName = "deepDisposeGenFileByToolSetIdx";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByToolSetIdx( ToolSetId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByScopeIdx( Short ScopeDefId )
	{
		final String S_ProcName = "deepDisposeGenFileByScopeIdx";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByScopeIdx( ScopeDefId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByGenDefIdx( short GenDefId )
	{
		final String S_ProcName = "deepDisposeGenFileByGenDefIdx";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByGenDefIdx( GenDefId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		IGiKbGenFileObj obj = readCachedGenFileByAltIdx( Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGenFileByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "deepDisposeGenFileByGelExecIdx";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByGelExecIdx( GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "deepDisposeGenFileByProbeIdx";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByProbeIdx( ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		final String S_ProcName = "deepDisposeGenFileByBodyIdx";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByBodyIdx( BodyTenantId,
				BodyGelCacheId,
				BodyGelId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByXSrcBundle( Long SourceBundleTenantId,
		Long SourceBundleGelCacheId,
		Long SourceBundleGelId )
	{
		final String S_ProcName = "deepDisposeGenFileByXSrcBundle";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByXSrcBundle( SourceBundleTenantId,
				SourceBundleGelCacheId,
				SourceBundleGelId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByXModName( Long ModuleNameTenantId,
		Long ModuleNameGelCacheId,
		Long ModuleNameGelId )
	{
		final String S_ProcName = "deepDisposeGenFileByXModName";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByXModName( ModuleNameTenantId,
				ModuleNameGelCacheId,
				ModuleNameGelId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByXBasePkg( Long BasePackageTenantId,
		Long BasePackageGelCacheId,
		Long BasePackageGelId )
	{
		final String S_ProcName = "deepDisposeGenFileByXBasePkg";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByXBasePkg( BasePackageTenantId,
				BasePackageGelCacheId,
				BasePackageGelId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByXSubPkg( Long SubPackageTenantId,
		Long SubPackageGelCacheId,
		Long SubPackageGelId )
	{
		final String S_ProcName = "deepDisposeGenFileByXSubPkg";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByXSubPkg( SubPackageTenantId,
				SubPackageGelCacheId,
				SubPackageGelId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByXExpClsName( Long ExpansionClassNameTenantId,
		Long ExpansionClassNameGelCacheId,
		Long ExpansionClassNameGelId )
	{
		final String S_ProcName = "deepDisposeGenFileByXExpClsName";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByXExpClsName( ExpansionClassNameTenantId,
				ExpansionClassNameGelCacheId,
				ExpansionClassNameGelId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByXExpKeyName( Long ExpansionKeyNameTenantId,
		Long ExpansionKeyNameGelCacheId,
		Long ExpansionKeyNameGelId )
	{
		final String S_ProcName = "deepDisposeGenFileByXExpKeyName";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByXExpKeyName( ExpansionKeyNameTenantId,
				ExpansionKeyNameGelCacheId,
				ExpansionKeyNameGelId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenFileByXExpFileName( Long ExpansionFileNameTenantId,
		Long ExpansionFileNameGelCacheId,
		Long ExpansionFileNameGelId )
	{
		final String S_ProcName = "deepDisposeGenFileByXExpFileName";
		IGiKbGenFileObj obj;
		List<IGiKbGenFileObj> arrayList = readCachedGenFileByXExpFileName( ExpansionFileNameTenantId,
				ExpansionFileNameGelCacheId,
				ExpansionFileNameGelId );
		if( arrayList != null )  {
			Iterator<IGiKbGenFileObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbGenFileObj updateGenFile( IGiKbGenFileObj Obj ) {
		IGiKbGenFileObj obj = Obj;
		schema.getGiKbBackingStore().getTableGenFile().updateGenFile( null,
			Obj.getGenFileRec() );
		if( Obj.getClassCode() == ((IGiKbSchemaObj)getSchema()).getGenFileTableObj().getClassCode() ) {
			obj = (IGiKbGenFileObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGenFile( IGiKbGenFileObj Obj ) {
		IGiKbGenFileObj obj = Obj;
		schema.getGiKbBackingStore().getTableGenFile().deleteGenFile( null,
			obj.getGenFileRec() );
		Obj.forget();
	}

	@Override
	public void deleteGenFileByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenFileObj obj = readGenFile(TenantId,
				CartridgeId,
				ItemId);
		if( obj != null ) {
			IGiKbGenFileEditObj editObj = (IGiKbGenFileEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGenFileEditObj)obj.beginEdit();
				if( editObj != null ) {
					editStarted = true;
				}
				else {
					editStarted = false;
				}
			}
			else {
				editStarted = false;
			}
			if( editObj != null ) {
				editObj.deleteInstance();
				if( editStarted ) {
					editObj.endEdit();
				}
			}
			obj.forget();
		}
		deepDisposeGenFileByItemIdIdx( TenantId,
				CartridgeId,
				ItemId );
	}

	@Override
	public void deleteGenFileByTenantIdx( long TenantId )
	{
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGenItemByTenantIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTenantIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByTenantIdx( null,
				TenantId );
		}
		deepDisposeGenFileByTenantIdx( TenantId );
	}

	@Override
	public void deleteGenFileByCartIdx( long TenantId,
		long CartridgeId )
	{
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		if( indexByCartIdx == null ) {
			indexByCartIdx = new HashMap< IGiKbGenItemByCartIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByCartIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByCartIdx.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByCartIdx( null,
				TenantId,
				CartridgeId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByCartIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByCartIdx( null,
				TenantId,
				CartridgeId );
		}
		deepDisposeGenFileByCartIdx( TenantId,
				CartridgeId );
	}

	@Override
	public void deleteGenFileByRuleTypeIdx( short RuleTypeId )
	{
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		if( indexByRuleTypeIdx == null ) {
			indexByRuleTypeIdx = new HashMap< IGiKbGenItemByRuleTypeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByRuleTypeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByRuleTypeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByRuleTypeIdx( null,
				RuleTypeId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByRuleTypeIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByRuleTypeIdx( null,
				RuleTypeId );
		}
		deepDisposeGenFileByRuleTypeIdx( RuleTypeId );
	}

	@Override
	public void deleteGenFileByToolSetIdx( short ToolSetId )
	{
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		if( indexByToolSetIdx == null ) {
			indexByToolSetIdx = new HashMap< IGiKbGenItemByToolSetIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByToolSetIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByToolSetIdx.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByToolSetIdx( null,
				ToolSetId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByToolSetIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByToolSetIdx( null,
				ToolSetId );
		}
		deepDisposeGenFileByToolSetIdx( ToolSetId );
	}

	@Override
	public void deleteGenFileByScopeIdx( Short ScopeDefId )
	{
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		if( indexByScopeIdx == null ) {
			indexByScopeIdx = new HashMap< IGiKbGenItemByScopeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByScopeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByScopeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByScopeIdx( null,
				ScopeDefId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByScopeIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByScopeIdx( null,
				ScopeDefId );
		}
		deepDisposeGenFileByScopeIdx( ScopeDefId );
	}

	@Override
	public void deleteGenFileByGenDefIdx( short GenDefId )
	{
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		if( indexByGenDefIdx == null ) {
			indexByGenDefIdx = new HashMap< IGiKbGenItemByGenDefIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByGenDefIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByGenDefIdx.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByGenDefIdx( null,
				GenDefId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByGenDefIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByGenDefIdx( null,
				GenDefId );
		}
		deepDisposeGenFileByGenDefIdx( GenDefId );
	}

	@Override
	public void deleteGenFileByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		if( indexByAltIdx == null ) {
			indexByAltIdx = new HashMap< IGiKbGenItemByAltIdxKey,
				IGiKbGenFileObj >();
		}
		IGiKbGenItemByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( Name );
		key.setRequiredToolSetId( ToolSetId );
		key.setOptionalScopeDefId( ScopeDefId );
		key.setRequiredGenDefId( GenDefId );
		IGiKbGenFileObj obj = null;
		if( indexByAltIdx.containsKey( key ) ) {
			obj = indexByAltIdx.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByAltIdx( null,
				Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByAltIdx( null,
				Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
		}
		deepDisposeGenFileByAltIdx( Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
	}

	@Override
	public void deleteGenFileByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		if( indexByGelExecIdx == null ) {
			indexByGelExecIdx = new HashMap< IGiKbGenItemByGelExecIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByGelExecIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByGelExecIdx.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByGelExecIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
		}
		deepDisposeGenFileByGelExecIdx( GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
	}

	@Override
	public void deleteGenFileByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		if( indexByProbeIdx == null ) {
			indexByProbeIdx = new HashMap< IGiKbGenItemByProbeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByProbeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByProbeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByProbeIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
		}
		deepDisposeGenFileByProbeIdx( ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
	}

	@Override
	public void deleteGenFileByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		IGiKbGenRuleByBodyIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenRule().newByBodyIdxKey();
		key.setOptionalBodyTenantId( BodyTenantId );
		key.setOptionalBodyGelCacheId( BodyGelCacheId );
		key.setOptionalBodyGelId( BodyGelId );
		if( indexByBodyIdx == null ) {
			indexByBodyIdx = new HashMap< IGiKbGenRuleByBodyIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByBodyIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByBodyIdx.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByBodyIdx( null,
				BodyTenantId,
				BodyGelCacheId,
				BodyGelId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByBodyIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByBodyIdx( null,
				BodyTenantId,
				BodyGelCacheId,
				BodyGelId );
		}
		deepDisposeGenFileByBodyIdx( BodyTenantId,
				BodyGelCacheId,
				BodyGelId );
	}

	@Override
	public void deleteGenFileByXSrcBundle( Long SourceBundleTenantId,
		Long SourceBundleGelCacheId,
		Long SourceBundleGelId )
	{
		IGiKbGenFileByXSrcBundleKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXSrcBundleKey();
		key.setOptionalSourceBundleTenantId( SourceBundleTenantId );
		key.setOptionalSourceBundleGelCacheId( SourceBundleGelCacheId );
		key.setOptionalSourceBundleGelId( SourceBundleGelId );
		if( indexByXSrcBundle == null ) {
			indexByXSrcBundle = new HashMap< IGiKbGenFileByXSrcBundleKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByXSrcBundle.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByXSrcBundle.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByXSrcBundle( null,
				SourceBundleTenantId,
				SourceBundleGelCacheId,
				SourceBundleGelId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByXSrcBundle.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByXSrcBundle( null,
				SourceBundleTenantId,
				SourceBundleGelCacheId,
				SourceBundleGelId );
		}
		deepDisposeGenFileByXSrcBundle( SourceBundleTenantId,
				SourceBundleGelCacheId,
				SourceBundleGelId );
	}

	@Override
	public void deleteGenFileByXModName( Long ModuleNameTenantId,
		Long ModuleNameGelCacheId,
		Long ModuleNameGelId )
	{
		IGiKbGenFileByXModNameKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXModNameKey();
		key.setOptionalModuleNameTenantId( ModuleNameTenantId );
		key.setOptionalModuleNameGelCacheId( ModuleNameGelCacheId );
		key.setOptionalModuleNameGelId( ModuleNameGelId );
		if( indexByXModName == null ) {
			indexByXModName = new HashMap< IGiKbGenFileByXModNameKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByXModName.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByXModName.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByXModName( null,
				ModuleNameTenantId,
				ModuleNameGelCacheId,
				ModuleNameGelId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByXModName.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByXModName( null,
				ModuleNameTenantId,
				ModuleNameGelCacheId,
				ModuleNameGelId );
		}
		deepDisposeGenFileByXModName( ModuleNameTenantId,
				ModuleNameGelCacheId,
				ModuleNameGelId );
	}

	@Override
	public void deleteGenFileByXBasePkg( Long BasePackageTenantId,
		Long BasePackageGelCacheId,
		Long BasePackageGelId )
	{
		IGiKbGenFileByXBasePkgKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXBasePkgKey();
		key.setOptionalBasePackageTenantId( BasePackageTenantId );
		key.setOptionalBasePackageGelCacheId( BasePackageGelCacheId );
		key.setOptionalBasePackageGelId( BasePackageGelId );
		if( indexByXBasePkg == null ) {
			indexByXBasePkg = new HashMap< IGiKbGenFileByXBasePkgKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByXBasePkg.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByXBasePkg.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByXBasePkg( null,
				BasePackageTenantId,
				BasePackageGelCacheId,
				BasePackageGelId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByXBasePkg.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByXBasePkg( null,
				BasePackageTenantId,
				BasePackageGelCacheId,
				BasePackageGelId );
		}
		deepDisposeGenFileByXBasePkg( BasePackageTenantId,
				BasePackageGelCacheId,
				BasePackageGelId );
	}

	@Override
	public void deleteGenFileByXSubPkg( Long SubPackageTenantId,
		Long SubPackageGelCacheId,
		Long SubPackageGelId )
	{
		IGiKbGenFileByXSubPkgKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXSubPkgKey();
		key.setOptionalSubPackageTenantId( SubPackageTenantId );
		key.setOptionalSubPackageGelCacheId( SubPackageGelCacheId );
		key.setOptionalSubPackageGelId( SubPackageGelId );
		if( indexByXSubPkg == null ) {
			indexByXSubPkg = new HashMap< IGiKbGenFileByXSubPkgKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByXSubPkg.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByXSubPkg.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByXSubPkg( null,
				SubPackageTenantId,
				SubPackageGelCacheId,
				SubPackageGelId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByXSubPkg.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByXSubPkg( null,
				SubPackageTenantId,
				SubPackageGelCacheId,
				SubPackageGelId );
		}
		deepDisposeGenFileByXSubPkg( SubPackageTenantId,
				SubPackageGelCacheId,
				SubPackageGelId );
	}

	@Override
	public void deleteGenFileByXExpClsName( Long ExpansionClassNameTenantId,
		Long ExpansionClassNameGelCacheId,
		Long ExpansionClassNameGelId )
	{
		IGiKbGenFileByXExpClsNameKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpClsNameKey();
		key.setOptionalExpansionClassNameTenantId( ExpansionClassNameTenantId );
		key.setOptionalExpansionClassNameGelCacheId( ExpansionClassNameGelCacheId );
		key.setOptionalExpansionClassNameGelId( ExpansionClassNameGelId );
		if( indexByXExpClsName == null ) {
			indexByXExpClsName = new HashMap< IGiKbGenFileByXExpClsNameKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByXExpClsName.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByXExpClsName.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByXExpClsName( null,
				ExpansionClassNameTenantId,
				ExpansionClassNameGelCacheId,
				ExpansionClassNameGelId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByXExpClsName.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByXExpClsName( null,
				ExpansionClassNameTenantId,
				ExpansionClassNameGelCacheId,
				ExpansionClassNameGelId );
		}
		deepDisposeGenFileByXExpClsName( ExpansionClassNameTenantId,
				ExpansionClassNameGelCacheId,
				ExpansionClassNameGelId );
	}

	@Override
	public void deleteGenFileByXExpKeyName( Long ExpansionKeyNameTenantId,
		Long ExpansionKeyNameGelCacheId,
		Long ExpansionKeyNameGelId )
	{
		IGiKbGenFileByXExpKeyNameKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpKeyNameKey();
		key.setOptionalExpansionKeyNameTenantId( ExpansionKeyNameTenantId );
		key.setOptionalExpansionKeyNameGelCacheId( ExpansionKeyNameGelCacheId );
		key.setOptionalExpansionKeyNameGelId( ExpansionKeyNameGelId );
		if( indexByXExpKeyName == null ) {
			indexByXExpKeyName = new HashMap< IGiKbGenFileByXExpKeyNameKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByXExpKeyName.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByXExpKeyName.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByXExpKeyName( null,
				ExpansionKeyNameTenantId,
				ExpansionKeyNameGelCacheId,
				ExpansionKeyNameGelId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByXExpKeyName.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByXExpKeyName( null,
				ExpansionKeyNameTenantId,
				ExpansionKeyNameGelCacheId,
				ExpansionKeyNameGelId );
		}
		deepDisposeGenFileByXExpKeyName( ExpansionKeyNameTenantId,
				ExpansionKeyNameGelCacheId,
				ExpansionKeyNameGelId );
	}

	@Override
	public void deleteGenFileByXExpFileName( Long ExpansionFileNameTenantId,
		Long ExpansionFileNameGelCacheId,
		Long ExpansionFileNameGelId )
	{
		IGiKbGenFileByXExpFileNameKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenFile().newByXExpFileNameKey();
		key.setOptionalExpansionFileNameTenantId( ExpansionFileNameTenantId );
		key.setOptionalExpansionFileNameGelCacheId( ExpansionFileNameGelCacheId );
		key.setOptionalExpansionFileNameGelId( ExpansionFileNameGelId );
		if( indexByXExpFileName == null ) {
			indexByXExpFileName = new HashMap< IGiKbGenFileByXExpFileNameKey,
				Map< IGiKbGenItemPKey, IGiKbGenFileObj > >();
		}
		if( indexByXExpFileName.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenFileObj> dict = indexByXExpFileName.get( key );
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByXExpFileName( null,
				ExpansionFileNameTenantId,
				ExpansionFileNameGelCacheId,
				ExpansionFileNameGelId );
			Iterator<IGiKbGenFileObj> iter = dict.values().iterator();
			IGiKbGenFileObj obj;
			List<IGiKbGenFileObj> toForget = new LinkedList<IGiKbGenFileObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByXExpFileName.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGenFile().deleteGenFileByXExpFileName( null,
				ExpansionFileNameTenantId,
				ExpansionFileNameGelCacheId,
				ExpansionFileNameGelId );
		}
		deepDisposeGenFileByXExpFileName( ExpansionFileNameTenantId,
				ExpansionFileNameGelCacheId,
				ExpansionFileNameGelId );
	}
}
