// Description: Java 25 Table Object implementation for GenBind.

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

public class GiKbGenBindTableObj
	implements IGiKbGenBindTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGenBind.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGenBind.CLASS_CODE;
	private Map<IGiKbGenItemPKey, IGiKbGenBindObj> members;
	private Map<IGiKbGenItemPKey, IGiKbGenBindObj> allGenBind;
	private Map< IGiKbGenItemByTenantIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenBindObj > > indexByTenantIdx;
	private Map< IGiKbGenItemByCartIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenBindObj > > indexByCartIdx;
	private Map< IGiKbGenItemByRuleTypeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenBindObj > > indexByRuleTypeIdx;
	private Map< IGiKbGenItemByToolSetIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenBindObj > > indexByToolSetIdx;
	private Map< IGiKbGenItemByScopeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenBindObj > > indexByScopeIdx;
	private Map< IGiKbGenItemByGenDefIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenBindObj > > indexByGenDefIdx;
	private Map< IGiKbGenItemByAltIdxKey,
		IGiKbGenBindObj > indexByAltIdx;
	private Map< IGiKbGenItemByGelExecIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenBindObj > > indexByGelExecIdx;
	private Map< IGiKbGenItemByProbeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenBindObj > > indexByProbeIdx;
	public static String TABLE_NAME = "GenBind";
	public static String TABLE_DBNAME = "kbgenbind";

	public GiKbGenBindTableObj() {
		schema = null;
		members = new HashMap<IGiKbGenItemPKey, IGiKbGenBindObj>();
		allGenBind = null;
		indexByTenantIdx = null;
		indexByCartIdx = null;
		indexByRuleTypeIdx = null;
		indexByToolSetIdx = null;
		indexByScopeIdx = null;
		indexByGenDefIdx = null;
		indexByAltIdx = null;
		indexByGelExecIdx = null;
		indexByProbeIdx = null;
	}

	public GiKbGenBindTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGenItemPKey, IGiKbGenBindObj>();
		allGenBind = null;
		indexByTenantIdx = null;
		indexByCartIdx = null;
		indexByRuleTypeIdx = null;
		indexByToolSetIdx = null;
		indexByScopeIdx = null;
		indexByGenDefIdx = null;
		indexByAltIdx = null;
		indexByGelExecIdx = null;
		indexByProbeIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbGenBindTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbGenBindTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allGenBind = null;
		indexByTenantIdx = null;
		indexByCartIdx = null;
		indexByRuleTypeIdx = null;
		indexByToolSetIdx = null;
		indexByScopeIdx = null;
		indexByGenDefIdx = null;
		indexByAltIdx = null;
		indexByGelExecIdx = null;
		indexByProbeIdx = null;
		List<IGiKbGenBindObj> toForget = new LinkedList<IGiKbGenBindObj>();
		IGiKbGenBindObj cur = null;
		Iterator<IGiKbGenBindObj> iter = members.values().iterator();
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
	 *	GiKbGenBindObj.
	 */
	@Override
	public IGiKbGenBindObj newInstance() {
		IGiKbGenBindObj inst = new GiKbGenBindObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGenBindObj.
	 */
	@Override
	public IGiKbGenBindEditObj newEditInstance( IGiKbGenBindObj orig ) {
		IGiKbGenBindEditObj edit = new GiKbGenBindEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGenBindObj realiseGenBind( IGiKbGenBindObj Obj ) {
		IGiKbGenBindObj obj = Obj;
		IGiKbGenItemPKey pkey = obj.getPKey();
		IGiKbGenBindObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGenBindObj existingObj = members.get( pkey );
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
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					indexByCartIdx.remove( keyCartIdx );
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					indexByRuleTypeIdx.remove( keyRuleTypeIdx );
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					indexByToolSetIdx.remove( keyToolSetIdx );
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					indexByScopeIdx.remove( keyScopeIdx );
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
				if( mapProbeIdx != null ) {
					indexByProbeIdx.remove( keyProbeIdx );
				}
			}
			// Keep passing the new object because it's the one with the record
			// that the base table needs to copy to the existing object from
			// the cache.
			keepObj = (IGiKbGenBindObj)schema.getGenItemTableObj().realiseGenItem( Obj );

			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGenItemByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					mapCartIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					mapRuleTypeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					mapToolSetIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					mapScopeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
				if( mapProbeIdx != null ) {
					mapProbeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGenBind != null ) {
				allGenBind.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj = (IGiKbGenBindObj)schema.getGenItemTableObj().realiseGenItem( keepObj );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGenBind != null ) {
				allGenBind.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGenItemByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					mapCartIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					mapRuleTypeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					mapToolSetIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					mapScopeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenBindObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
				if( mapProbeIdx != null ) {
					mapProbeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGenBindObj createGenBind( IGiKbGenBindObj Obj ) {
		IGiKbGenBindObj obj = Obj;
		IGiKbGenBind rec = obj.getGenBindRec();
		schema.getGiKbBackingStore().getTableGenBind().createGenBind(
			null,
			rec );
		obj.copyRecToPKey();
		if( obj.getClassCode() == runtimeClassCode ) {
			obj = (IGiKbGenBindObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGenBindObj readGenBind( IGiKbGenItemPKey pkey ) {
		return( readGenBind( pkey, false ) );
	}

	@Override
	public IGiKbGenBindObj readGenBind( IGiKbGenItemPKey pkey, boolean forceRead ) {
		IGiKbGenBindObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGenBind readRec = schema.getGiKbBackingStore().getTableGenBind().readDerivedByItemIdIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredCartridgeId(),
						pkey.getRequiredItemId() );
			if( readRec != null ) {
				obj = (IGiKbGenBindObj)schema.getGenItemTableObj().constructByClassCode( readRec.getClassCode() );
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGenBindObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGenBindObj readGenBind( long TenantId,
		long CartridgeId,
		long ItemId ) {
		return( readGenBind( TenantId,
			CartridgeId,
			ItemId, false ) );
	}

	@Override
	public IGiKbGenBindObj readGenBind( long TenantId,
		long CartridgeId,
		long ItemId, boolean forceRead ) {
		IGiKbGenBindObj obj = null;
		IGiKbGenBind readRec = schema.getGiKbBackingStore().getTableGenBind().readDerivedByItemIdIdx( null,
			TenantId,
			CartridgeId,
			ItemId );
		if( readRec != null ) {
				obj = (IGiKbGenBindObj)schema.getGenItemTableObj().constructByClassCode( readRec.getClassCode() );
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGenBindObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGenBindObj readCachedGenBind( IGiKbGenItemPKey pkey ) {
		IGiKbGenBindObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGenBind( IGiKbGenBindObj obj )
	{
		final String S_ProcName = "GiKbGenBindTableObj.reallyDeepDisposeGenBind() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGenItemPKey pkey = obj.getPKey();
		IGiKbGenBindObj existing = readCachedGenBind( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );

		schema.getGelExecutableTableObj().deepDisposeGelExecutableByPIdx( existing.getOptionalGelExecutableTenantId(),
						existing.getOptionalGelExecutableGelCacheId(),
						existing.getOptionalGelExecutableId() );


		schema.getGenItemTableObj().reallyDeepDisposeGenItem( obj );
	}
	@Override
	public void deepDisposeGenBind( IGiKbGenItemPKey pkey ) {
		IGiKbGenBindObj obj = readCachedGenBind( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGenBindObj lockGenBind( IGiKbGenItemPKey pkey ) {
		IGiKbGenBindObj locked = null;
		IGiKbGenBind lockRec = schema.getGiKbBackingStore().getTableGenBind().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = (IGiKbGenBindObj)schema.getGenItemTableObj().constructByClassCode( lockRec.getClassCode() );
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGenBindObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGenBind", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGenBindObj> readAllGenBind() {
		return( readAllGenBind( false ) );
	}

	@Override
	public List<IGiKbGenBindObj> readAllGenBind( boolean forceRead ) {
		final String S_ProcName = "readAllGenBind";
		if( ( allGenBind == null ) || forceRead ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> map = new HashMap<IGiKbGenItemPKey,IGiKbGenBindObj>();
			allGenBind = map;
			IGiKbGenBind[] recList = schema.getGiKbBackingStore().getTableGenBind().readAllDerived( null );
			IGiKbGenBind rec;
			IGiKbGenBindObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenBindObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenBindObj realised = (IGiKbGenBindObj)obj.realise();
			}
		}
		int len = allGenBind.size();
		IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
		Iterator<IGiKbGenBindObj> valIter = allGenBind.values().iterator();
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
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
		List<IGiKbGenBindObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenBindObj> readCachedAllGenBind() {
		final String S_ProcName = "readCachedAllGenBind";
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>();
		if( allGenBind != null ) {
			int len = allGenBind.size();
			IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
			Iterator<IGiKbGenBindObj> valIter = allGenBind.values().iterator();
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
		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
	public IGiKbGenBindObj readGenBindByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		return( readGenBindByItemIdIdx( TenantId,
			CartridgeId,
			ItemId,
			false ) );
	}

	@Override
	public IGiKbGenBindObj readGenBindByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId, boolean forceRead )
	{
		IGiKbGenItemPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		IGiKbGenBindObj obj = readGenBind( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByTenantIdx( long TenantId )
	{
		return( readGenBindByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenBindByTenantIdx";
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGenItemByTenantIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenBindObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenBindObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenBindObj realised = (IGiKbGenBindObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
		Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
		List<IGiKbGenBindObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByCartIdx( long TenantId,
		long CartridgeId )
	{
		return( readGenBindByCartIdx( TenantId,
			CartridgeId,
			false ) );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByCartIdx( long TenantId,
		long CartridgeId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenBindByCartIdx";
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
		if( indexByCartIdx == null ) {
			indexByCartIdx = new HashMap< IGiKbGenItemByCartIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( ( ! forceRead ) && indexByCartIdx.containsKey( key ) ) {
			dict = indexByCartIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenBindObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByCartIdx( null,
				TenantId,
				CartridgeId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenBindObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenBindObj realised = (IGiKbGenBindObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByCartIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
		Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
		List<IGiKbGenBindObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByRuleTypeIdx( short RuleTypeId )
	{
		return( readGenBindByRuleTypeIdx( RuleTypeId,
			false ) );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByRuleTypeIdx( short RuleTypeId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenBindByRuleTypeIdx";
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
		if( indexByRuleTypeIdx == null ) {
			indexByRuleTypeIdx = new HashMap< IGiKbGenItemByRuleTypeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( ( ! forceRead ) && indexByRuleTypeIdx.containsKey( key ) ) {
			dict = indexByRuleTypeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenBindObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByRuleTypeIdx( null,
				RuleTypeId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenBindObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenBindObj realised = (IGiKbGenBindObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByRuleTypeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
		Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
		List<IGiKbGenBindObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByToolSetIdx( short ToolSetId )
	{
		return( readGenBindByToolSetIdx( ToolSetId,
			false ) );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByToolSetIdx( short ToolSetId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenBindByToolSetIdx";
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
		if( indexByToolSetIdx == null ) {
			indexByToolSetIdx = new HashMap< IGiKbGenItemByToolSetIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( ( ! forceRead ) && indexByToolSetIdx.containsKey( key ) ) {
			dict = indexByToolSetIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenBindObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByToolSetIdx( null,
				ToolSetId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenBindObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenBindObj realised = (IGiKbGenBindObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByToolSetIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
		Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
		List<IGiKbGenBindObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByScopeIdx( Short ScopeDefId )
	{
		return( readGenBindByScopeIdx( ScopeDefId,
			false ) );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByScopeIdx( Short ScopeDefId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenBindByScopeIdx";
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
		if( indexByScopeIdx == null ) {
			indexByScopeIdx = new HashMap< IGiKbGenItemByScopeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( ( ! forceRead ) && indexByScopeIdx.containsKey( key ) ) {
			dict = indexByScopeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenBindObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByScopeIdx( null,
				ScopeDefId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenBindObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenBindObj realised = (IGiKbGenBindObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByScopeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
		Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
		List<IGiKbGenBindObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByGenDefIdx( short GenDefId )
	{
		return( readGenBindByGenDefIdx( GenDefId,
			false ) );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByGenDefIdx( short GenDefId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenBindByGenDefIdx";
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
		if( indexByGenDefIdx == null ) {
			indexByGenDefIdx = new HashMap< IGiKbGenItemByGenDefIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( ( ! forceRead ) && indexByGenDefIdx.containsKey( key ) ) {
			dict = indexByGenDefIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenBindObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByGenDefIdx( null,
				GenDefId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenBindObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenBindObj realised = (IGiKbGenBindObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGenDefIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
		Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
		List<IGiKbGenBindObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGenBindObj readGenBindByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		return( readGenBindByAltIdx( Name,
			ToolSetId,
			ScopeDefId,
			GenDefId,
			false ) );
	}

	@Override
	public IGiKbGenBindObj readGenBindByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId, boolean forceRead )
	{
		if( indexByAltIdx == null ) {
			indexByAltIdx = new HashMap< IGiKbGenItemByAltIdxKey,
				IGiKbGenBindObj >();
		}
		IGiKbGenItemByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( Name );
		key.setRequiredToolSetId( ToolSetId );
		key.setOptionalScopeDefId( ScopeDefId );
		key.setRequiredGenDefId( GenDefId );
		IGiKbGenBindObj obj = null;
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
				obj = (IGiKbGenBindObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbGenBindObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		return( readGenBindByGelExecIdx( GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId,
			false ) );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenBindByGelExecIdx";
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
		if( indexByGelExecIdx == null ) {
			indexByGelExecIdx = new HashMap< IGiKbGenItemByGelExecIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( ( ! forceRead ) && indexByGelExecIdx.containsKey( key ) ) {
			dict = indexByGelExecIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenBindObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenBindObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenBindObj realised = (IGiKbGenBindObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGelExecIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
		Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
		List<IGiKbGenBindObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		return( readGenBindByProbeIdx( ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId,
			false ) );
	}

	@Override
	public List<IGiKbGenBindObj> readGenBindByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenBindByProbeIdx";
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
		if( indexByProbeIdx == null ) {
			indexByProbeIdx = new HashMap< IGiKbGenItemByProbeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( ( ! forceRead ) && indexByProbeIdx.containsKey( key ) ) {
			dict = indexByProbeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenBindObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenBindObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenBindObj realised = (IGiKbGenBindObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByProbeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
		Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
		List<IGiKbGenBindObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGenBindObj readCachedGenBindByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenBindObj obj = null;
		IGiKbGenItemPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		obj = readCachedGenBind( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGenBindObj> readCachedGenBindByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGenBindByTenantIdx";
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
				Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
			IGiKbGenBindObj obj;
			Iterator<IGiKbGenBindObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
	public List<IGiKbGenBindObj> readCachedGenBindByCartIdx( long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "readCachedGenBindByCartIdx";
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>();
		if( indexByCartIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
			if( indexByCartIdx.containsKey( key ) ) {
				dict = indexByCartIdx.get( key );
				int len = dict.size();
				IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
				Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
			IGiKbGenBindObj obj;
			Iterator<IGiKbGenBindObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
	public List<IGiKbGenBindObj> readCachedGenBindByRuleTypeIdx( short RuleTypeId )
	{
		final String S_ProcName = "readCachedGenBindByRuleTypeIdx";
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>();
		if( indexByRuleTypeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
			if( indexByRuleTypeIdx.containsKey( key ) ) {
				dict = indexByRuleTypeIdx.get( key );
				int len = dict.size();
				IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
				Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
			IGiKbGenBindObj obj;
			Iterator<IGiKbGenBindObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
	public List<IGiKbGenBindObj> readCachedGenBindByToolSetIdx( short ToolSetId )
	{
		final String S_ProcName = "readCachedGenBindByToolSetIdx";
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>();
		if( indexByToolSetIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
			if( indexByToolSetIdx.containsKey( key ) ) {
				dict = indexByToolSetIdx.get( key );
				int len = dict.size();
				IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
				Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
			IGiKbGenBindObj obj;
			Iterator<IGiKbGenBindObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
	public List<IGiKbGenBindObj> readCachedGenBindByScopeIdx( Short ScopeDefId )
	{
		final String S_ProcName = "readCachedGenBindByScopeIdx";
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>();
		if( indexByScopeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
			if( indexByScopeIdx.containsKey( key ) ) {
				dict = indexByScopeIdx.get( key );
				int len = dict.size();
				IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
				Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
			IGiKbGenBindObj obj;
			Iterator<IGiKbGenBindObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
	public List<IGiKbGenBindObj> readCachedGenBindByGenDefIdx( short GenDefId )
	{
		final String S_ProcName = "readCachedGenBindByGenDefIdx";
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>();
		if( indexByGenDefIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
			if( indexByGenDefIdx.containsKey( key ) ) {
				dict = indexByGenDefIdx.get( key );
				int len = dict.size();
				IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
				Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
			IGiKbGenBindObj obj;
			Iterator<IGiKbGenBindObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
	public IGiKbGenBindObj readCachedGenBindByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		IGiKbGenBindObj obj = null;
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
				Iterator<IGiKbGenBindObj> valIter = members.values().iterator();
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
			Iterator<IGiKbGenBindObj> valIter = members.values().iterator();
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
	public List<IGiKbGenBindObj> readCachedGenBindByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "readCachedGenBindByGelExecIdx";
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>();
		if( indexByGelExecIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
			if( indexByGelExecIdx.containsKey( key ) ) {
				dict = indexByGelExecIdx.get( key );
				int len = dict.size();
				IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
				Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
			IGiKbGenBindObj obj;
			Iterator<IGiKbGenBindObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
	public List<IGiKbGenBindObj> readCachedGenBindByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "readCachedGenBindByProbeIdx";
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		ArrayList<IGiKbGenBindObj> arrayList = new ArrayList<IGiKbGenBindObj>();
		if( indexByProbeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict;
			if( indexByProbeIdx.containsKey( key ) ) {
				dict = indexByProbeIdx.get( key );
				int len = dict.size();
				IGiKbGenBindObj arr[] = new IGiKbGenBindObj[len];
				Iterator<IGiKbGenBindObj> valIter = dict.values().iterator();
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
			IGiKbGenBindObj obj;
			Iterator<IGiKbGenBindObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenBindObj> cmp = new Comparator<IGiKbGenBindObj>() {
			@Override
			public int compare( IGiKbGenBindObj lhs, IGiKbGenBindObj rhs ) {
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
	public void deepDisposeGenBindByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenBindObj obj = readCachedGenBindByItemIdIdx( TenantId,
				CartridgeId,
				ItemId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGenBindByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGenBindByTenantIdx";
		IGiKbGenBindObj obj;
		List<IGiKbGenBindObj> arrayList = readCachedGenBindByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGenBindObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenBindByCartIdx( long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "deepDisposeGenBindByCartIdx";
		IGiKbGenBindObj obj;
		List<IGiKbGenBindObj> arrayList = readCachedGenBindByCartIdx( TenantId,
				CartridgeId );
		if( arrayList != null )  {
			Iterator<IGiKbGenBindObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenBindByRuleTypeIdx( short RuleTypeId )
	{
		final String S_ProcName = "deepDisposeGenBindByRuleTypeIdx";
		IGiKbGenBindObj obj;
		List<IGiKbGenBindObj> arrayList = readCachedGenBindByRuleTypeIdx( RuleTypeId );
		if( arrayList != null )  {
			Iterator<IGiKbGenBindObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenBindByToolSetIdx( short ToolSetId )
	{
		final String S_ProcName = "deepDisposeGenBindByToolSetIdx";
		IGiKbGenBindObj obj;
		List<IGiKbGenBindObj> arrayList = readCachedGenBindByToolSetIdx( ToolSetId );
		if( arrayList != null )  {
			Iterator<IGiKbGenBindObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenBindByScopeIdx( Short ScopeDefId )
	{
		final String S_ProcName = "deepDisposeGenBindByScopeIdx";
		IGiKbGenBindObj obj;
		List<IGiKbGenBindObj> arrayList = readCachedGenBindByScopeIdx( ScopeDefId );
		if( arrayList != null )  {
			Iterator<IGiKbGenBindObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenBindByGenDefIdx( short GenDefId )
	{
		final String S_ProcName = "deepDisposeGenBindByGenDefIdx";
		IGiKbGenBindObj obj;
		List<IGiKbGenBindObj> arrayList = readCachedGenBindByGenDefIdx( GenDefId );
		if( arrayList != null )  {
			Iterator<IGiKbGenBindObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenBindByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		IGiKbGenBindObj obj = readCachedGenBindByAltIdx( Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGenBindByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "deepDisposeGenBindByGelExecIdx";
		IGiKbGenBindObj obj;
		List<IGiKbGenBindObj> arrayList = readCachedGenBindByGelExecIdx( GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
		if( arrayList != null )  {
			Iterator<IGiKbGenBindObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenBindByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "deepDisposeGenBindByProbeIdx";
		IGiKbGenBindObj obj;
		List<IGiKbGenBindObj> arrayList = readCachedGenBindByProbeIdx( ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
		if( arrayList != null )  {
			Iterator<IGiKbGenBindObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbGenBindObj updateGenBind( IGiKbGenBindObj Obj ) {
		IGiKbGenBindObj obj = Obj;
		schema.getGiKbBackingStore().getTableGenBind().updateGenBind( null,
			Obj.getGenBindRec() );
		if( Obj.getClassCode() == ((IGiKbSchemaObj)getSchema()).getGenBindTableObj().getClassCode() ) {
			obj = (IGiKbGenBindObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGenBind( IGiKbGenBindObj Obj ) {
		IGiKbGenBindObj obj = Obj;
		schema.getGiKbBackingStore().getTableGenBind().deleteGenBind( null,
			obj.getGenBindRec() );
		Obj.forget();
	}

	@Override
	public void deleteGenBindByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenBindObj obj = readGenBind(TenantId,
				CartridgeId,
				ItemId);
		if( obj != null ) {
			IGiKbGenBindEditObj editObj = (IGiKbGenBindEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGenBindEditObj)obj.beginEdit();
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
		deepDisposeGenBindByItemIdIdx( TenantId,
				CartridgeId,
				ItemId );
	}

	@Override
	public void deleteGenBindByTenantIdx( long TenantId )
	{
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGenItemByTenantIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGenBindObj> iter = dict.values().iterator();
			IGiKbGenBindObj obj;
			List<IGiKbGenBindObj> toForget = new LinkedList<IGiKbGenBindObj>();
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
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByTenantIdx( null,
				TenantId );
		}
		deepDisposeGenBindByTenantIdx( TenantId );
	}

	@Override
	public void deleteGenBindByCartIdx( long TenantId,
		long CartridgeId )
	{
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		if( indexByCartIdx == null ) {
			indexByCartIdx = new HashMap< IGiKbGenItemByCartIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( indexByCartIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict = indexByCartIdx.get( key );
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByCartIdx( null,
				TenantId,
				CartridgeId );
			Iterator<IGiKbGenBindObj> iter = dict.values().iterator();
			IGiKbGenBindObj obj;
			List<IGiKbGenBindObj> toForget = new LinkedList<IGiKbGenBindObj>();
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
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByCartIdx( null,
				TenantId,
				CartridgeId );
		}
		deepDisposeGenBindByCartIdx( TenantId,
				CartridgeId );
	}

	@Override
	public void deleteGenBindByRuleTypeIdx( short RuleTypeId )
	{
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		if( indexByRuleTypeIdx == null ) {
			indexByRuleTypeIdx = new HashMap< IGiKbGenItemByRuleTypeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( indexByRuleTypeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict = indexByRuleTypeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByRuleTypeIdx( null,
				RuleTypeId );
			Iterator<IGiKbGenBindObj> iter = dict.values().iterator();
			IGiKbGenBindObj obj;
			List<IGiKbGenBindObj> toForget = new LinkedList<IGiKbGenBindObj>();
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
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByRuleTypeIdx( null,
				RuleTypeId );
		}
		deepDisposeGenBindByRuleTypeIdx( RuleTypeId );
	}

	@Override
	public void deleteGenBindByToolSetIdx( short ToolSetId )
	{
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		if( indexByToolSetIdx == null ) {
			indexByToolSetIdx = new HashMap< IGiKbGenItemByToolSetIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( indexByToolSetIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict = indexByToolSetIdx.get( key );
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByToolSetIdx( null,
				ToolSetId );
			Iterator<IGiKbGenBindObj> iter = dict.values().iterator();
			IGiKbGenBindObj obj;
			List<IGiKbGenBindObj> toForget = new LinkedList<IGiKbGenBindObj>();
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
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByToolSetIdx( null,
				ToolSetId );
		}
		deepDisposeGenBindByToolSetIdx( ToolSetId );
	}

	@Override
	public void deleteGenBindByScopeIdx( Short ScopeDefId )
	{
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		if( indexByScopeIdx == null ) {
			indexByScopeIdx = new HashMap< IGiKbGenItemByScopeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( indexByScopeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict = indexByScopeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByScopeIdx( null,
				ScopeDefId );
			Iterator<IGiKbGenBindObj> iter = dict.values().iterator();
			IGiKbGenBindObj obj;
			List<IGiKbGenBindObj> toForget = new LinkedList<IGiKbGenBindObj>();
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
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByScopeIdx( null,
				ScopeDefId );
		}
		deepDisposeGenBindByScopeIdx( ScopeDefId );
	}

	@Override
	public void deleteGenBindByGenDefIdx( short GenDefId )
	{
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		if( indexByGenDefIdx == null ) {
			indexByGenDefIdx = new HashMap< IGiKbGenItemByGenDefIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( indexByGenDefIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict = indexByGenDefIdx.get( key );
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByGenDefIdx( null,
				GenDefId );
			Iterator<IGiKbGenBindObj> iter = dict.values().iterator();
			IGiKbGenBindObj obj;
			List<IGiKbGenBindObj> toForget = new LinkedList<IGiKbGenBindObj>();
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
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByGenDefIdx( null,
				GenDefId );
		}
		deepDisposeGenBindByGenDefIdx( GenDefId );
	}

	@Override
	public void deleteGenBindByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		if( indexByAltIdx == null ) {
			indexByAltIdx = new HashMap< IGiKbGenItemByAltIdxKey,
				IGiKbGenBindObj >();
		}
		IGiKbGenItemByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( Name );
		key.setRequiredToolSetId( ToolSetId );
		key.setOptionalScopeDefId( ScopeDefId );
		key.setRequiredGenDefId( GenDefId );
		IGiKbGenBindObj obj = null;
		if( indexByAltIdx.containsKey( key ) ) {
			obj = indexByAltIdx.get( key );
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByAltIdx( null,
				Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByAltIdx( null,
				Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
		}
		deepDisposeGenBindByAltIdx( Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
	}

	@Override
	public void deleteGenBindByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		if( indexByGelExecIdx == null ) {
			indexByGelExecIdx = new HashMap< IGiKbGenItemByGelExecIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( indexByGelExecIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict = indexByGelExecIdx.get( key );
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
			Iterator<IGiKbGenBindObj> iter = dict.values().iterator();
			IGiKbGenBindObj obj;
			List<IGiKbGenBindObj> toForget = new LinkedList<IGiKbGenBindObj>();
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
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
		}
		deepDisposeGenBindByGelExecIdx( GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
	}

	@Override
	public void deleteGenBindByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		if( indexByProbeIdx == null ) {
			indexByProbeIdx = new HashMap< IGiKbGenItemByProbeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenBindObj > >();
		}
		if( indexByProbeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenBindObj> dict = indexByProbeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
			Iterator<IGiKbGenBindObj> iter = dict.values().iterator();
			IGiKbGenBindObj obj;
			List<IGiKbGenBindObj> toForget = new LinkedList<IGiKbGenBindObj>();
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
			schema.getGiKbBackingStore().getTableGenBind().deleteGenBindByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
		}
		deepDisposeGenBindByProbeIdx( ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
	}
}
