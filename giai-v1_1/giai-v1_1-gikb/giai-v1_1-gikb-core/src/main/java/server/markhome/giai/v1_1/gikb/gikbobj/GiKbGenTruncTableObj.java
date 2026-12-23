// Description: Java 25 Table Object implementation for GenTrunc.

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

public class GiKbGenTruncTableObj
	implements IGiKbGenTruncTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGenTrunc.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGenTrunc.CLASS_CODE;
	private Map<IGiKbGenItemPKey, IGiKbGenTruncObj> members;
	private Map<IGiKbGenItemPKey, IGiKbGenTruncObj> allGenTrunc;
	private Map< IGiKbGenItemByTenantIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj > > indexByTenantIdx;
	private Map< IGiKbGenItemByCartIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj > > indexByCartIdx;
	private Map< IGiKbGenItemByRuleTypeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj > > indexByRuleTypeIdx;
	private Map< IGiKbGenItemByToolSetIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj > > indexByToolSetIdx;
	private Map< IGiKbGenItemByScopeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj > > indexByScopeIdx;
	private Map< IGiKbGenItemByGenDefIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj > > indexByGenDefIdx;
	private Map< IGiKbGenItemByAltIdxKey,
		IGiKbGenTruncObj > indexByAltIdx;
	private Map< IGiKbGenItemByGelExecIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj > > indexByGelExecIdx;
	private Map< IGiKbGenItemByProbeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj > > indexByProbeIdx;
	private Map< IGiKbGenRuleByBodyIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj > > indexByBodyIdx;
	public static String TABLE_NAME = "GenTrunc";
	public static String TABLE_DBNAME = "kbgentrunc";

	public GiKbGenTruncTableObj() {
		schema = null;
		members = new HashMap<IGiKbGenItemPKey, IGiKbGenTruncObj>();
		allGenTrunc = null;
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
	}

	public GiKbGenTruncTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGenItemPKey, IGiKbGenTruncObj>();
		allGenTrunc = null;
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
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbGenTruncTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbGenTruncTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allGenTrunc = null;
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
		List<IGiKbGenTruncObj> toForget = new LinkedList<IGiKbGenTruncObj>();
		IGiKbGenTruncObj cur = null;
		Iterator<IGiKbGenTruncObj> iter = members.values().iterator();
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
	 *	GiKbGenTruncObj.
	 */
	@Override
	public IGiKbGenTruncObj newInstance() {
		IGiKbGenTruncObj inst = new GiKbGenTruncObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGenTruncObj.
	 */
	@Override
	public IGiKbGenTruncEditObj newEditInstance( IGiKbGenTruncObj orig ) {
		IGiKbGenTruncEditObj edit = new GiKbGenTruncEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGenTruncObj realiseGenTrunc( IGiKbGenTruncObj Obj ) {
		IGiKbGenTruncObj obj = Obj;
		IGiKbGenItemPKey pkey = obj.getPKey();
		IGiKbGenTruncObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGenTruncObj existingObj = members.get( pkey );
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
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					indexByCartIdx.remove( keyCartIdx );
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					indexByRuleTypeIdx.remove( keyRuleTypeIdx );
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					indexByToolSetIdx.remove( keyToolSetIdx );
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					indexByScopeIdx.remove( keyScopeIdx );
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapBodyIdx = indexByBodyIdx.get( keyBodyIdx );
				if( mapBodyIdx != null ) {
					indexByBodyIdx.remove( keyBodyIdx );
				}
			}
			// Keep passing the new object because it's the one with the record
			// that the base table needs to copy to the existing object from
			// the cache.
			keepObj = (IGiKbGenTruncObj)schema.getGenRuleTableObj().realiseGenRule( Obj );

			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGenItemByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					mapCartIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					mapRuleTypeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					mapToolSetIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					mapScopeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapBodyIdx = indexByBodyIdx.get( keyBodyIdx );
				if( mapBodyIdx != null ) {
					mapBodyIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGenTrunc != null ) {
				allGenTrunc.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj = (IGiKbGenTruncObj)schema.getGenRuleTableObj().realiseGenRule( keepObj );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGenTrunc != null ) {
				allGenTrunc.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGenItemByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					mapCartIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					mapRuleTypeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					mapToolSetIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					mapScopeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenTruncObj > mapBodyIdx = indexByBodyIdx.get( keyBodyIdx );
				if( mapBodyIdx != null ) {
					mapBodyIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGenTruncObj createGenTrunc( IGiKbGenTruncObj Obj ) {
		IGiKbGenTruncObj obj = Obj;
		IGiKbGenTrunc rec = obj.getGenTruncRec();
		schema.getGiKbBackingStore().getTableGenTrunc().createGenTrunc(
			null,
			rec );
		obj.copyRecToPKey();
		if( obj.getClassCode() == runtimeClassCode ) {
			obj = (IGiKbGenTruncObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGenTruncObj readGenTrunc( IGiKbGenItemPKey pkey ) {
		return( readGenTrunc( pkey, false ) );
	}

	@Override
	public IGiKbGenTruncObj readGenTrunc( IGiKbGenItemPKey pkey, boolean forceRead ) {
		IGiKbGenTruncObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGenTrunc readRec = schema.getGiKbBackingStore().getTableGenTrunc().readDerivedByItemIdIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredCartridgeId(),
						pkey.getRequiredItemId() );
			if( readRec != null ) {
				obj = (IGiKbGenTruncObj)schema.getGenItemTableObj().constructByClassCode( readRec.getClassCode() );
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGenTruncObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGenTruncObj readGenTrunc( long TenantId,
		long CartridgeId,
		long ItemId ) {
		return( readGenTrunc( TenantId,
			CartridgeId,
			ItemId, false ) );
	}

	@Override
	public IGiKbGenTruncObj readGenTrunc( long TenantId,
		long CartridgeId,
		long ItemId, boolean forceRead ) {
		IGiKbGenTruncObj obj = null;
		IGiKbGenTrunc readRec = schema.getGiKbBackingStore().getTableGenTrunc().readDerivedByItemIdIdx( null,
			TenantId,
			CartridgeId,
			ItemId );
		if( readRec != null ) {
				obj = (IGiKbGenTruncObj)schema.getGenItemTableObj().constructByClassCode( readRec.getClassCode() );
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGenTruncObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGenTruncObj readCachedGenTrunc( IGiKbGenItemPKey pkey ) {
		IGiKbGenTruncObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGenTrunc( IGiKbGenTruncObj obj )
	{
		final String S_ProcName = "GiKbGenTruncTableObj.reallyDeepDisposeGenTrunc() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGenItemPKey pkey = obj.getPKey();
		IGiKbGenTruncObj existing = readCachedGenTrunc( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );

		schema.getGelExecutableTableObj().deepDisposeGelExecutableByPIdx( existing.getOptionalBodyTenantId(),
						existing.getOptionalBodyGelCacheId(),
						existing.getOptionalBodyGelId() );
		schema.getGelExecutableTableObj().deepDisposeGelExecutableByPIdx( existing.getOptionalGelExecutableTenantId(),
						existing.getOptionalGelExecutableGelCacheId(),
						existing.getOptionalGelExecutableId() );


		schema.getGenRuleTableObj().reallyDeepDisposeGenRule( obj );
	}
	@Override
	public void deepDisposeGenTrunc( IGiKbGenItemPKey pkey ) {
		IGiKbGenTruncObj obj = readCachedGenTrunc( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGenTruncObj lockGenTrunc( IGiKbGenItemPKey pkey ) {
		IGiKbGenTruncObj locked = null;
		IGiKbGenTrunc lockRec = schema.getGiKbBackingStore().getTableGenTrunc().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = (IGiKbGenTruncObj)schema.getGenItemTableObj().constructByClassCode( lockRec.getClassCode() );
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGenTruncObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGenTrunc", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGenTruncObj> readAllGenTrunc() {
		return( readAllGenTrunc( false ) );
	}

	@Override
	public List<IGiKbGenTruncObj> readAllGenTrunc( boolean forceRead ) {
		final String S_ProcName = "readAllGenTrunc";
		if( ( allGenTrunc == null ) || forceRead ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> map = new HashMap<IGiKbGenItemPKey,IGiKbGenTruncObj>();
			allGenTrunc = map;
			IGiKbGenTrunc[] recList = schema.getGiKbBackingStore().getTableGenTrunc().readAllDerived( null );
			IGiKbGenTrunc rec;
			IGiKbGenTruncObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenTruncObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenTruncObj realised = (IGiKbGenTruncObj)obj.realise();
			}
		}
		int len = allGenTrunc.size();
		IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
		Iterator<IGiKbGenTruncObj> valIter = allGenTrunc.values().iterator();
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
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
		List<IGiKbGenTruncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenTruncObj> readCachedAllGenTrunc() {
		final String S_ProcName = "readCachedAllGenTrunc";
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>();
		if( allGenTrunc != null ) {
			int len = allGenTrunc.size();
			IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
			Iterator<IGiKbGenTruncObj> valIter = allGenTrunc.values().iterator();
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
		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
	public IGiKbGenTruncObj readGenTruncByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		return( readGenTruncByItemIdIdx( TenantId,
			CartridgeId,
			ItemId,
			false ) );
	}

	@Override
	public IGiKbGenTruncObj readGenTruncByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId, boolean forceRead )
	{
		IGiKbGenItemPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		IGiKbGenTruncObj obj = readGenTrunc( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByTenantIdx( long TenantId )
	{
		return( readGenTruncByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenTruncByTenantIdx";
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGenItemByTenantIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenTruncObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenTruncObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenTruncObj realised = (IGiKbGenTruncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
		Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
		List<IGiKbGenTruncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByCartIdx( long TenantId,
		long CartridgeId )
	{
		return( readGenTruncByCartIdx( TenantId,
			CartridgeId,
			false ) );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByCartIdx( long TenantId,
		long CartridgeId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenTruncByCartIdx";
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
		if( indexByCartIdx == null ) {
			indexByCartIdx = new HashMap< IGiKbGenItemByCartIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( ( ! forceRead ) && indexByCartIdx.containsKey( key ) ) {
			dict = indexByCartIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenTruncObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByCartIdx( null,
				TenantId,
				CartridgeId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenTruncObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenTruncObj realised = (IGiKbGenTruncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByCartIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
		Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
		List<IGiKbGenTruncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByRuleTypeIdx( short RuleTypeId )
	{
		return( readGenTruncByRuleTypeIdx( RuleTypeId,
			false ) );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByRuleTypeIdx( short RuleTypeId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenTruncByRuleTypeIdx";
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
		if( indexByRuleTypeIdx == null ) {
			indexByRuleTypeIdx = new HashMap< IGiKbGenItemByRuleTypeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( ( ! forceRead ) && indexByRuleTypeIdx.containsKey( key ) ) {
			dict = indexByRuleTypeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenTruncObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByRuleTypeIdx( null,
				RuleTypeId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenTruncObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenTruncObj realised = (IGiKbGenTruncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByRuleTypeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
		Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
		List<IGiKbGenTruncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByToolSetIdx( short ToolSetId )
	{
		return( readGenTruncByToolSetIdx( ToolSetId,
			false ) );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByToolSetIdx( short ToolSetId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenTruncByToolSetIdx";
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
		if( indexByToolSetIdx == null ) {
			indexByToolSetIdx = new HashMap< IGiKbGenItemByToolSetIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( ( ! forceRead ) && indexByToolSetIdx.containsKey( key ) ) {
			dict = indexByToolSetIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenTruncObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByToolSetIdx( null,
				ToolSetId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenTruncObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenTruncObj realised = (IGiKbGenTruncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByToolSetIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
		Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
		List<IGiKbGenTruncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByScopeIdx( Short ScopeDefId )
	{
		return( readGenTruncByScopeIdx( ScopeDefId,
			false ) );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByScopeIdx( Short ScopeDefId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenTruncByScopeIdx";
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
		if( indexByScopeIdx == null ) {
			indexByScopeIdx = new HashMap< IGiKbGenItemByScopeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( ( ! forceRead ) && indexByScopeIdx.containsKey( key ) ) {
			dict = indexByScopeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenTruncObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByScopeIdx( null,
				ScopeDefId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenTruncObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenTruncObj realised = (IGiKbGenTruncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByScopeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
		Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
		List<IGiKbGenTruncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByGenDefIdx( short GenDefId )
	{
		return( readGenTruncByGenDefIdx( GenDefId,
			false ) );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByGenDefIdx( short GenDefId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenTruncByGenDefIdx";
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
		if( indexByGenDefIdx == null ) {
			indexByGenDefIdx = new HashMap< IGiKbGenItemByGenDefIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( ( ! forceRead ) && indexByGenDefIdx.containsKey( key ) ) {
			dict = indexByGenDefIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenTruncObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByGenDefIdx( null,
				GenDefId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenTruncObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenTruncObj realised = (IGiKbGenTruncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGenDefIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
		Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
		List<IGiKbGenTruncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGenTruncObj readGenTruncByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		return( readGenTruncByAltIdx( Name,
			ToolSetId,
			ScopeDefId,
			GenDefId,
			false ) );
	}

	@Override
	public IGiKbGenTruncObj readGenTruncByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId, boolean forceRead )
	{
		if( indexByAltIdx == null ) {
			indexByAltIdx = new HashMap< IGiKbGenItemByAltIdxKey,
				IGiKbGenTruncObj >();
		}
		IGiKbGenItemByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( Name );
		key.setRequiredToolSetId( ToolSetId );
		key.setOptionalScopeDefId( ScopeDefId );
		key.setRequiredGenDefId( GenDefId );
		IGiKbGenTruncObj obj = null;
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
				obj = (IGiKbGenTruncObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbGenTruncObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		return( readGenTruncByGelExecIdx( GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId,
			false ) );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenTruncByGelExecIdx";
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
		if( indexByGelExecIdx == null ) {
			indexByGelExecIdx = new HashMap< IGiKbGenItemByGelExecIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( ( ! forceRead ) && indexByGelExecIdx.containsKey( key ) ) {
			dict = indexByGelExecIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenTruncObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenTruncObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenTruncObj realised = (IGiKbGenTruncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGelExecIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
		Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
		List<IGiKbGenTruncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		return( readGenTruncByProbeIdx( ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId,
			false ) );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenTruncByProbeIdx";
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
		if( indexByProbeIdx == null ) {
			indexByProbeIdx = new HashMap< IGiKbGenItemByProbeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( ( ! forceRead ) && indexByProbeIdx.containsKey( key ) ) {
			dict = indexByProbeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenTruncObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenTruncObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenTruncObj realised = (IGiKbGenTruncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByProbeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
		Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
		List<IGiKbGenTruncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		return( readGenTruncByBodyIdx( BodyTenantId,
			BodyGelCacheId,
			BodyGelId,
			false ) );
	}

	@Override
	public List<IGiKbGenTruncObj> readGenTruncByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenTruncByBodyIdx";
		IGiKbGenRuleByBodyIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenRule().newByBodyIdxKey();
		key.setOptionalBodyTenantId( BodyTenantId );
		key.setOptionalBodyGelCacheId( BodyGelCacheId );
		key.setOptionalBodyGelId( BodyGelId );
		Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
		if( indexByBodyIdx == null ) {
			indexByBodyIdx = new HashMap< IGiKbGenRuleByBodyIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( ( ! forceRead ) && indexByBodyIdx.containsKey( key ) ) {
			dict = indexByBodyIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenTruncObj>();
			IGiKbGenRuleObj obj;
			IGiKbGenRule[] recList = schema.getGiKbBackingStore().getTableGenRule().readDerivedByBodyIdx( null,
				BodyTenantId,
				BodyGelCacheId,
				BodyGelId );
			IGiKbGenRule rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenTruncObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenTruncObj realised = (IGiKbGenTruncObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByBodyIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
		Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
		List<IGiKbGenTruncObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGenTruncObj readCachedGenTruncByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenTruncObj obj = null;
		IGiKbGenItemPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		obj = readCachedGenTrunc( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGenTruncObj> readCachedGenTruncByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGenTruncByTenantIdx";
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
				Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
			IGiKbGenTruncObj obj;
			Iterator<IGiKbGenTruncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
	public List<IGiKbGenTruncObj> readCachedGenTruncByCartIdx( long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "readCachedGenTruncByCartIdx";
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>();
		if( indexByCartIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
			if( indexByCartIdx.containsKey( key ) ) {
				dict = indexByCartIdx.get( key );
				int len = dict.size();
				IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
				Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
			IGiKbGenTruncObj obj;
			Iterator<IGiKbGenTruncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
	public List<IGiKbGenTruncObj> readCachedGenTruncByRuleTypeIdx( short RuleTypeId )
	{
		final String S_ProcName = "readCachedGenTruncByRuleTypeIdx";
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>();
		if( indexByRuleTypeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
			if( indexByRuleTypeIdx.containsKey( key ) ) {
				dict = indexByRuleTypeIdx.get( key );
				int len = dict.size();
				IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
				Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
			IGiKbGenTruncObj obj;
			Iterator<IGiKbGenTruncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
	public List<IGiKbGenTruncObj> readCachedGenTruncByToolSetIdx( short ToolSetId )
	{
		final String S_ProcName = "readCachedGenTruncByToolSetIdx";
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>();
		if( indexByToolSetIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
			if( indexByToolSetIdx.containsKey( key ) ) {
				dict = indexByToolSetIdx.get( key );
				int len = dict.size();
				IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
				Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
			IGiKbGenTruncObj obj;
			Iterator<IGiKbGenTruncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
	public List<IGiKbGenTruncObj> readCachedGenTruncByScopeIdx( Short ScopeDefId )
	{
		final String S_ProcName = "readCachedGenTruncByScopeIdx";
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>();
		if( indexByScopeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
			if( indexByScopeIdx.containsKey( key ) ) {
				dict = indexByScopeIdx.get( key );
				int len = dict.size();
				IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
				Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
			IGiKbGenTruncObj obj;
			Iterator<IGiKbGenTruncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
	public List<IGiKbGenTruncObj> readCachedGenTruncByGenDefIdx( short GenDefId )
	{
		final String S_ProcName = "readCachedGenTruncByGenDefIdx";
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>();
		if( indexByGenDefIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
			if( indexByGenDefIdx.containsKey( key ) ) {
				dict = indexByGenDefIdx.get( key );
				int len = dict.size();
				IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
				Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
			IGiKbGenTruncObj obj;
			Iterator<IGiKbGenTruncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
	public IGiKbGenTruncObj readCachedGenTruncByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		IGiKbGenTruncObj obj = null;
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
				Iterator<IGiKbGenTruncObj> valIter = members.values().iterator();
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
			Iterator<IGiKbGenTruncObj> valIter = members.values().iterator();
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
	public List<IGiKbGenTruncObj> readCachedGenTruncByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "readCachedGenTruncByGelExecIdx";
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>();
		if( indexByGelExecIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
			if( indexByGelExecIdx.containsKey( key ) ) {
				dict = indexByGelExecIdx.get( key );
				int len = dict.size();
				IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
				Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
			IGiKbGenTruncObj obj;
			Iterator<IGiKbGenTruncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
	public List<IGiKbGenTruncObj> readCachedGenTruncByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "readCachedGenTruncByProbeIdx";
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>();
		if( indexByProbeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
			if( indexByProbeIdx.containsKey( key ) ) {
				dict = indexByProbeIdx.get( key );
				int len = dict.size();
				IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
				Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
			IGiKbGenTruncObj obj;
			Iterator<IGiKbGenTruncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
	public List<IGiKbGenTruncObj> readCachedGenTruncByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		final String S_ProcName = "readCachedGenTruncByBodyIdx";
		IGiKbGenRuleByBodyIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenRule().newByBodyIdxKey();
		key.setOptionalBodyTenantId( BodyTenantId );
		key.setOptionalBodyGelCacheId( BodyGelCacheId );
		key.setOptionalBodyGelId( BodyGelId );
		ArrayList<IGiKbGenTruncObj> arrayList = new ArrayList<IGiKbGenTruncObj>();
		if( indexByBodyIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict;
			if( indexByBodyIdx.containsKey( key ) ) {
				dict = indexByBodyIdx.get( key );
				int len = dict.size();
				IGiKbGenTruncObj arr[] = new IGiKbGenTruncObj[len];
				Iterator<IGiKbGenTruncObj> valIter = dict.values().iterator();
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
			IGiKbGenTruncObj obj;
			Iterator<IGiKbGenTruncObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenTruncObj> cmp = new Comparator<IGiKbGenTruncObj>() {
			@Override
			public int compare( IGiKbGenTruncObj lhs, IGiKbGenTruncObj rhs ) {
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
	public void deepDisposeGenTruncByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenTruncObj obj = readCachedGenTruncByItemIdIdx( TenantId,
				CartridgeId,
				ItemId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGenTruncByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGenTruncByTenantIdx";
		IGiKbGenTruncObj obj;
		List<IGiKbGenTruncObj> arrayList = readCachedGenTruncByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGenTruncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenTruncByCartIdx( long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "deepDisposeGenTruncByCartIdx";
		IGiKbGenTruncObj obj;
		List<IGiKbGenTruncObj> arrayList = readCachedGenTruncByCartIdx( TenantId,
				CartridgeId );
		if( arrayList != null )  {
			Iterator<IGiKbGenTruncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenTruncByRuleTypeIdx( short RuleTypeId )
	{
		final String S_ProcName = "deepDisposeGenTruncByRuleTypeIdx";
		IGiKbGenTruncObj obj;
		List<IGiKbGenTruncObj> arrayList = readCachedGenTruncByRuleTypeIdx( RuleTypeId );
		if( arrayList != null )  {
			Iterator<IGiKbGenTruncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenTruncByToolSetIdx( short ToolSetId )
	{
		final String S_ProcName = "deepDisposeGenTruncByToolSetIdx";
		IGiKbGenTruncObj obj;
		List<IGiKbGenTruncObj> arrayList = readCachedGenTruncByToolSetIdx( ToolSetId );
		if( arrayList != null )  {
			Iterator<IGiKbGenTruncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenTruncByScopeIdx( Short ScopeDefId )
	{
		final String S_ProcName = "deepDisposeGenTruncByScopeIdx";
		IGiKbGenTruncObj obj;
		List<IGiKbGenTruncObj> arrayList = readCachedGenTruncByScopeIdx( ScopeDefId );
		if( arrayList != null )  {
			Iterator<IGiKbGenTruncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenTruncByGenDefIdx( short GenDefId )
	{
		final String S_ProcName = "deepDisposeGenTruncByGenDefIdx";
		IGiKbGenTruncObj obj;
		List<IGiKbGenTruncObj> arrayList = readCachedGenTruncByGenDefIdx( GenDefId );
		if( arrayList != null )  {
			Iterator<IGiKbGenTruncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenTruncByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		IGiKbGenTruncObj obj = readCachedGenTruncByAltIdx( Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGenTruncByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "deepDisposeGenTruncByGelExecIdx";
		IGiKbGenTruncObj obj;
		List<IGiKbGenTruncObj> arrayList = readCachedGenTruncByGelExecIdx( GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
		if( arrayList != null )  {
			Iterator<IGiKbGenTruncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenTruncByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "deepDisposeGenTruncByProbeIdx";
		IGiKbGenTruncObj obj;
		List<IGiKbGenTruncObj> arrayList = readCachedGenTruncByProbeIdx( ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
		if( arrayList != null )  {
			Iterator<IGiKbGenTruncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenTruncByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		final String S_ProcName = "deepDisposeGenTruncByBodyIdx";
		IGiKbGenTruncObj obj;
		List<IGiKbGenTruncObj> arrayList = readCachedGenTruncByBodyIdx( BodyTenantId,
				BodyGelCacheId,
				BodyGelId );
		if( arrayList != null )  {
			Iterator<IGiKbGenTruncObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbGenTruncObj updateGenTrunc( IGiKbGenTruncObj Obj ) {
		IGiKbGenTruncObj obj = Obj;
		schema.getGiKbBackingStore().getTableGenTrunc().updateGenTrunc( null,
			Obj.getGenTruncRec() );
		if( Obj.getClassCode() == ((IGiKbSchemaObj)getSchema()).getGenTruncTableObj().getClassCode() ) {
			obj = (IGiKbGenTruncObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGenTrunc( IGiKbGenTruncObj Obj ) {
		IGiKbGenTruncObj obj = Obj;
		schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTrunc( null,
			obj.getGenTruncRec() );
		Obj.forget();
	}

	@Override
	public void deleteGenTruncByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenTruncObj obj = readGenTrunc(TenantId,
				CartridgeId,
				ItemId);
		if( obj != null ) {
			IGiKbGenTruncEditObj editObj = (IGiKbGenTruncEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGenTruncEditObj)obj.beginEdit();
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
		deepDisposeGenTruncByItemIdIdx( TenantId,
				CartridgeId,
				ItemId );
	}

	@Override
	public void deleteGenTruncByTenantIdx( long TenantId )
	{
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGenItemByTenantIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGenTruncObj> iter = dict.values().iterator();
			IGiKbGenTruncObj obj;
			List<IGiKbGenTruncObj> toForget = new LinkedList<IGiKbGenTruncObj>();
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
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByTenantIdx( null,
				TenantId );
		}
		deepDisposeGenTruncByTenantIdx( TenantId );
	}

	@Override
	public void deleteGenTruncByCartIdx( long TenantId,
		long CartridgeId )
	{
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		if( indexByCartIdx == null ) {
			indexByCartIdx = new HashMap< IGiKbGenItemByCartIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( indexByCartIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict = indexByCartIdx.get( key );
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByCartIdx( null,
				TenantId,
				CartridgeId );
			Iterator<IGiKbGenTruncObj> iter = dict.values().iterator();
			IGiKbGenTruncObj obj;
			List<IGiKbGenTruncObj> toForget = new LinkedList<IGiKbGenTruncObj>();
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
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByCartIdx( null,
				TenantId,
				CartridgeId );
		}
		deepDisposeGenTruncByCartIdx( TenantId,
				CartridgeId );
	}

	@Override
	public void deleteGenTruncByRuleTypeIdx( short RuleTypeId )
	{
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		if( indexByRuleTypeIdx == null ) {
			indexByRuleTypeIdx = new HashMap< IGiKbGenItemByRuleTypeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( indexByRuleTypeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict = indexByRuleTypeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByRuleTypeIdx( null,
				RuleTypeId );
			Iterator<IGiKbGenTruncObj> iter = dict.values().iterator();
			IGiKbGenTruncObj obj;
			List<IGiKbGenTruncObj> toForget = new LinkedList<IGiKbGenTruncObj>();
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
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByRuleTypeIdx( null,
				RuleTypeId );
		}
		deepDisposeGenTruncByRuleTypeIdx( RuleTypeId );
	}

	@Override
	public void deleteGenTruncByToolSetIdx( short ToolSetId )
	{
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		if( indexByToolSetIdx == null ) {
			indexByToolSetIdx = new HashMap< IGiKbGenItemByToolSetIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( indexByToolSetIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict = indexByToolSetIdx.get( key );
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByToolSetIdx( null,
				ToolSetId );
			Iterator<IGiKbGenTruncObj> iter = dict.values().iterator();
			IGiKbGenTruncObj obj;
			List<IGiKbGenTruncObj> toForget = new LinkedList<IGiKbGenTruncObj>();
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
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByToolSetIdx( null,
				ToolSetId );
		}
		deepDisposeGenTruncByToolSetIdx( ToolSetId );
	}

	@Override
	public void deleteGenTruncByScopeIdx( Short ScopeDefId )
	{
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		if( indexByScopeIdx == null ) {
			indexByScopeIdx = new HashMap< IGiKbGenItemByScopeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( indexByScopeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict = indexByScopeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByScopeIdx( null,
				ScopeDefId );
			Iterator<IGiKbGenTruncObj> iter = dict.values().iterator();
			IGiKbGenTruncObj obj;
			List<IGiKbGenTruncObj> toForget = new LinkedList<IGiKbGenTruncObj>();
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
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByScopeIdx( null,
				ScopeDefId );
		}
		deepDisposeGenTruncByScopeIdx( ScopeDefId );
	}

	@Override
	public void deleteGenTruncByGenDefIdx( short GenDefId )
	{
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		if( indexByGenDefIdx == null ) {
			indexByGenDefIdx = new HashMap< IGiKbGenItemByGenDefIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( indexByGenDefIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict = indexByGenDefIdx.get( key );
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByGenDefIdx( null,
				GenDefId );
			Iterator<IGiKbGenTruncObj> iter = dict.values().iterator();
			IGiKbGenTruncObj obj;
			List<IGiKbGenTruncObj> toForget = new LinkedList<IGiKbGenTruncObj>();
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
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByGenDefIdx( null,
				GenDefId );
		}
		deepDisposeGenTruncByGenDefIdx( GenDefId );
	}

	@Override
	public void deleteGenTruncByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		if( indexByAltIdx == null ) {
			indexByAltIdx = new HashMap< IGiKbGenItemByAltIdxKey,
				IGiKbGenTruncObj >();
		}
		IGiKbGenItemByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( Name );
		key.setRequiredToolSetId( ToolSetId );
		key.setOptionalScopeDefId( ScopeDefId );
		key.setRequiredGenDefId( GenDefId );
		IGiKbGenTruncObj obj = null;
		if( indexByAltIdx.containsKey( key ) ) {
			obj = indexByAltIdx.get( key );
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByAltIdx( null,
				Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByAltIdx( null,
				Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
		}
		deepDisposeGenTruncByAltIdx( Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
	}

	@Override
	public void deleteGenTruncByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		if( indexByGelExecIdx == null ) {
			indexByGelExecIdx = new HashMap< IGiKbGenItemByGelExecIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( indexByGelExecIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict = indexByGelExecIdx.get( key );
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
			Iterator<IGiKbGenTruncObj> iter = dict.values().iterator();
			IGiKbGenTruncObj obj;
			List<IGiKbGenTruncObj> toForget = new LinkedList<IGiKbGenTruncObj>();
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
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
		}
		deepDisposeGenTruncByGelExecIdx( GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
	}

	@Override
	public void deleteGenTruncByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		if( indexByProbeIdx == null ) {
			indexByProbeIdx = new HashMap< IGiKbGenItemByProbeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( indexByProbeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict = indexByProbeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
			Iterator<IGiKbGenTruncObj> iter = dict.values().iterator();
			IGiKbGenTruncObj obj;
			List<IGiKbGenTruncObj> toForget = new LinkedList<IGiKbGenTruncObj>();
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
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
		}
		deepDisposeGenTruncByProbeIdx( ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
	}

	@Override
	public void deleteGenTruncByBodyIdx( Long BodyTenantId,
		Long BodyGelCacheId,
		Long BodyGelId )
	{
		IGiKbGenRuleByBodyIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenRule().newByBodyIdxKey();
		key.setOptionalBodyTenantId( BodyTenantId );
		key.setOptionalBodyGelCacheId( BodyGelCacheId );
		key.setOptionalBodyGelId( BodyGelId );
		if( indexByBodyIdx == null ) {
			indexByBodyIdx = new HashMap< IGiKbGenRuleByBodyIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenTruncObj > >();
		}
		if( indexByBodyIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenTruncObj> dict = indexByBodyIdx.get( key );
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByBodyIdx( null,
				BodyTenantId,
				BodyGelCacheId,
				BodyGelId );
			Iterator<IGiKbGenTruncObj> iter = dict.values().iterator();
			IGiKbGenTruncObj obj;
			List<IGiKbGenTruncObj> toForget = new LinkedList<IGiKbGenTruncObj>();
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
			schema.getGiKbBackingStore().getTableGenTrunc().deleteGenTruncByBodyIdx( null,
				BodyTenantId,
				BodyGelCacheId,
				BodyGelId );
		}
		deepDisposeGenTruncByBodyIdx( BodyTenantId,
				BodyGelCacheId,
				BodyGelId );
	}
}
