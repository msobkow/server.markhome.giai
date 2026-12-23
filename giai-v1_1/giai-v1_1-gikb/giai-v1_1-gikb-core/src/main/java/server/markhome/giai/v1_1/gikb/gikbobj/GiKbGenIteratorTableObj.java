// Description: Java 25 Table Object implementation for GenIterator.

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

public class GiKbGenIteratorTableObj
	implements IGiKbGenIteratorTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGenIterator.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGenIterator.CLASS_CODE;
	private Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> members;
	private Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> allGenIterator;
	private Map< IGiKbGenItemByTenantIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > > indexByTenantIdx;
	private Map< IGiKbGenItemByCartIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > > indexByCartIdx;
	private Map< IGiKbGenItemByRuleTypeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > > indexByRuleTypeIdx;
	private Map< IGiKbGenItemByToolSetIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > > indexByToolSetIdx;
	private Map< IGiKbGenItemByScopeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > > indexByScopeIdx;
	private Map< IGiKbGenItemByGenDefIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > > indexByGenDefIdx;
	private Map< IGiKbGenItemByAltIdxKey,
		IGiKbGenIteratorObj > indexByAltIdx;
	private Map< IGiKbGenItemByGelExecIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > > indexByGelExecIdx;
	private Map< IGiKbGenItemByProbeIdxKey,
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > > indexByProbeIdx;
	public static String TABLE_NAME = "GenIterator";
	public static String TABLE_DBNAME = "kbgeniter";

	public GiKbGenIteratorTableObj() {
		schema = null;
		members = new HashMap<IGiKbGenItemPKey, IGiKbGenIteratorObj>();
		allGenIterator = null;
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

	public GiKbGenIteratorTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGenItemPKey, IGiKbGenIteratorObj>();
		allGenIterator = null;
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
		return GiKbGenIteratorTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbGenIteratorTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allGenIterator = null;
		indexByTenantIdx = null;
		indexByCartIdx = null;
		indexByRuleTypeIdx = null;
		indexByToolSetIdx = null;
		indexByScopeIdx = null;
		indexByGenDefIdx = null;
		indexByAltIdx = null;
		indexByGelExecIdx = null;
		indexByProbeIdx = null;
		List<IGiKbGenIteratorObj> toForget = new LinkedList<IGiKbGenIteratorObj>();
		IGiKbGenIteratorObj cur = null;
		Iterator<IGiKbGenIteratorObj> iter = members.values().iterator();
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
	 *	GiKbGenIteratorObj.
	 */
	@Override
	public IGiKbGenIteratorObj newInstance() {
		IGiKbGenIteratorObj inst = new GiKbGenIteratorObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGenIteratorObj.
	 */
	@Override
	public IGiKbGenIteratorEditObj newEditInstance( IGiKbGenIteratorObj orig ) {
		IGiKbGenIteratorEditObj edit = new GiKbGenIteratorEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGenIteratorObj realiseGenIterator( IGiKbGenIteratorObj Obj ) {
		IGiKbGenIteratorObj obj = Obj;
		IGiKbGenItemPKey pkey = obj.getPKey();
		IGiKbGenIteratorObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGenIteratorObj existingObj = members.get( pkey );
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
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					indexByCartIdx.remove( keyCartIdx );
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					indexByRuleTypeIdx.remove( keyRuleTypeIdx );
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					indexByToolSetIdx.remove( keyToolSetIdx );
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					indexByScopeIdx.remove( keyScopeIdx );
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
				if( mapProbeIdx != null ) {
					indexByProbeIdx.remove( keyProbeIdx );
				}
			}
			// Keep passing the new object because it's the one with the record
			// that the base table needs to copy to the existing object from
			// the cache.
			keepObj = (IGiKbGenIteratorObj)schema.getGenItemTableObj().realiseGenItem( Obj );

			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGenItemByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					mapCartIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					mapRuleTypeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					mapToolSetIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					mapScopeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
				if( mapProbeIdx != null ) {
					mapProbeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGenIterator != null ) {
				allGenIterator.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj = (IGiKbGenIteratorObj)schema.getGenItemTableObj().realiseGenItem( keepObj );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGenIterator != null ) {
				allGenIterator.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGenItemByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCartIdx != null ) {
				IGiKbGenItemByCartIdxKey keyCartIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
				keyCartIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCartIdx.setRequiredCartridgeId( keepObj.getRequiredCartridgeId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapCartIdx = indexByCartIdx.get( keyCartIdx );
				if( mapCartIdx != null ) {
					mapCartIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByRuleTypeIdx != null ) {
				IGiKbGenItemByRuleTypeIdxKey keyRuleTypeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
				keyRuleTypeIdx.setRequiredRuleTypeId( keepObj.getRequiredRuleTypeId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapRuleTypeIdx = indexByRuleTypeIdx.get( keyRuleTypeIdx );
				if( mapRuleTypeIdx != null ) {
					mapRuleTypeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByToolSetIdx != null ) {
				IGiKbGenItemByToolSetIdxKey keyToolSetIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
				keyToolSetIdx.setRequiredToolSetId( keepObj.getRequiredToolSetId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapToolSetIdx = indexByToolSetIdx.get( keyToolSetIdx );
				if( mapToolSetIdx != null ) {
					mapToolSetIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByScopeIdx != null ) {
				IGiKbGenItemByScopeIdxKey keyScopeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
				keyScopeIdx.setOptionalScopeDefId( keepObj.getOptionalScopeDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapScopeIdx = indexByScopeIdx.get( keyScopeIdx );
				if( mapScopeIdx != null ) {
					mapScopeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGenDefIdx != null ) {
				IGiKbGenItemByGenDefIdxKey keyGenDefIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
				keyGenDefIdx.setRequiredGenDefId( keepObj.getRequiredGenDefId() );
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapGenDefIdx = indexByGenDefIdx.get( keyGenDefIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapGelExecIdx = indexByGelExecIdx.get( keyGelExecIdx );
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
				Map<IGiKbGenItemPKey, IGiKbGenIteratorObj > mapProbeIdx = indexByProbeIdx.get( keyProbeIdx );
				if( mapProbeIdx != null ) {
					mapProbeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGenIteratorObj createGenIterator( IGiKbGenIteratorObj Obj ) {
		IGiKbGenIteratorObj obj = Obj;
		IGiKbGenIterator rec = obj.getGenIteratorRec();
		schema.getGiKbBackingStore().getTableGenIterator().createGenIterator(
			null,
			rec );
		obj.copyRecToPKey();
		if( obj.getClassCode() == runtimeClassCode ) {
			obj = (IGiKbGenIteratorObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGenIteratorObj readGenIterator( IGiKbGenItemPKey pkey ) {
		return( readGenIterator( pkey, false ) );
	}

	@Override
	public IGiKbGenIteratorObj readGenIterator( IGiKbGenItemPKey pkey, boolean forceRead ) {
		IGiKbGenIteratorObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGenIterator readRec = schema.getGiKbBackingStore().getTableGenIterator().readDerivedByItemIdIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredCartridgeId(),
						pkey.getRequiredItemId() );
			if( readRec != null ) {
				obj = (IGiKbGenIteratorObj)schema.getGenItemTableObj().constructByClassCode( readRec.getClassCode() );
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGenIteratorObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGenIteratorObj readGenIterator( long TenantId,
		long CartridgeId,
		long ItemId ) {
		return( readGenIterator( TenantId,
			CartridgeId,
			ItemId, false ) );
	}

	@Override
	public IGiKbGenIteratorObj readGenIterator( long TenantId,
		long CartridgeId,
		long ItemId, boolean forceRead ) {
		IGiKbGenIteratorObj obj = null;
		IGiKbGenIterator readRec = schema.getGiKbBackingStore().getTableGenIterator().readDerivedByItemIdIdx( null,
			TenantId,
			CartridgeId,
			ItemId );
		if( readRec != null ) {
				obj = (IGiKbGenIteratorObj)schema.getGenItemTableObj().constructByClassCode( readRec.getClassCode() );
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGenIteratorObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGenIteratorObj readCachedGenIterator( IGiKbGenItemPKey pkey ) {
		IGiKbGenIteratorObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGenIterator( IGiKbGenIteratorObj obj )
	{
		final String S_ProcName = "GiKbGenIteratorTableObj.reallyDeepDisposeGenIterator() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGenItemPKey pkey = obj.getPKey();
		IGiKbGenIteratorObj existing = readCachedGenIterator( pkey );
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
	public void deepDisposeGenIterator( IGiKbGenItemPKey pkey ) {
		IGiKbGenIteratorObj obj = readCachedGenIterator( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGenIteratorObj lockGenIterator( IGiKbGenItemPKey pkey ) {
		IGiKbGenIteratorObj locked = null;
		IGiKbGenIterator lockRec = schema.getGiKbBackingStore().getTableGenIterator().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = (IGiKbGenIteratorObj)schema.getGenItemTableObj().constructByClassCode( lockRec.getClassCode() );
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGenIteratorObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGenIterator", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGenIteratorObj> readAllGenIterator() {
		return( readAllGenIterator( false ) );
	}

	@Override
	public List<IGiKbGenIteratorObj> readAllGenIterator( boolean forceRead ) {
		final String S_ProcName = "readAllGenIterator";
		if( ( allGenIterator == null ) || forceRead ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> map = new HashMap<IGiKbGenItemPKey,IGiKbGenIteratorObj>();
			allGenIterator = map;
			IGiKbGenIterator[] recList = schema.getGiKbBackingStore().getTableGenIterator().readAllDerived( null );
			IGiKbGenIterator rec;
			IGiKbGenIteratorObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenIteratorObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenIteratorObj realised = (IGiKbGenIteratorObj)obj.realise();
			}
		}
		int len = allGenIterator.size();
		IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
		Iterator<IGiKbGenIteratorObj> valIter = allGenIterator.values().iterator();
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
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
		List<IGiKbGenIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenIteratorObj> readCachedAllGenIterator() {
		final String S_ProcName = "readCachedAllGenIterator";
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>();
		if( allGenIterator != null ) {
			int len = allGenIterator.size();
			IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
			Iterator<IGiKbGenIteratorObj> valIter = allGenIterator.values().iterator();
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
		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
	public IGiKbGenIteratorObj readGenIteratorByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		return( readGenIteratorByItemIdIdx( TenantId,
			CartridgeId,
			ItemId,
			false ) );
	}

	@Override
	public IGiKbGenIteratorObj readGenIteratorByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId, boolean forceRead )
	{
		IGiKbGenItemPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		IGiKbGenIteratorObj obj = readGenIterator( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByTenantIdx( long TenantId )
	{
		return( readGenIteratorByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenIteratorByTenantIdx";
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGenItemByTenantIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenIteratorObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenIteratorObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenIteratorObj realised = (IGiKbGenIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
		Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
		List<IGiKbGenIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByCartIdx( long TenantId,
		long CartridgeId )
	{
		return( readGenIteratorByCartIdx( TenantId,
			CartridgeId,
			false ) );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByCartIdx( long TenantId,
		long CartridgeId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenIteratorByCartIdx";
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
		if( indexByCartIdx == null ) {
			indexByCartIdx = new HashMap< IGiKbGenItemByCartIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByCartIdx.containsKey( key ) ) {
			dict = indexByCartIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenIteratorObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByCartIdx( null,
				TenantId,
				CartridgeId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenIteratorObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenIteratorObj realised = (IGiKbGenIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByCartIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
		Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
		List<IGiKbGenIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByRuleTypeIdx( short RuleTypeId )
	{
		return( readGenIteratorByRuleTypeIdx( RuleTypeId,
			false ) );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByRuleTypeIdx( short RuleTypeId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenIteratorByRuleTypeIdx";
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
		if( indexByRuleTypeIdx == null ) {
			indexByRuleTypeIdx = new HashMap< IGiKbGenItemByRuleTypeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByRuleTypeIdx.containsKey( key ) ) {
			dict = indexByRuleTypeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenIteratorObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByRuleTypeIdx( null,
				RuleTypeId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenIteratorObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenIteratorObj realised = (IGiKbGenIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByRuleTypeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
		Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
		List<IGiKbGenIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByToolSetIdx( short ToolSetId )
	{
		return( readGenIteratorByToolSetIdx( ToolSetId,
			false ) );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByToolSetIdx( short ToolSetId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenIteratorByToolSetIdx";
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
		if( indexByToolSetIdx == null ) {
			indexByToolSetIdx = new HashMap< IGiKbGenItemByToolSetIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByToolSetIdx.containsKey( key ) ) {
			dict = indexByToolSetIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenIteratorObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByToolSetIdx( null,
				ToolSetId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenIteratorObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenIteratorObj realised = (IGiKbGenIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByToolSetIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
		Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
		List<IGiKbGenIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByScopeIdx( Short ScopeDefId )
	{
		return( readGenIteratorByScopeIdx( ScopeDefId,
			false ) );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByScopeIdx( Short ScopeDefId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenIteratorByScopeIdx";
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
		if( indexByScopeIdx == null ) {
			indexByScopeIdx = new HashMap< IGiKbGenItemByScopeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByScopeIdx.containsKey( key ) ) {
			dict = indexByScopeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenIteratorObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByScopeIdx( null,
				ScopeDefId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenIteratorObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenIteratorObj realised = (IGiKbGenIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByScopeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
		Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
		List<IGiKbGenIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByGenDefIdx( short GenDefId )
	{
		return( readGenIteratorByGenDefIdx( GenDefId,
			false ) );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByGenDefIdx( short GenDefId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenIteratorByGenDefIdx";
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
		if( indexByGenDefIdx == null ) {
			indexByGenDefIdx = new HashMap< IGiKbGenItemByGenDefIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByGenDefIdx.containsKey( key ) ) {
			dict = indexByGenDefIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenIteratorObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByGenDefIdx( null,
				GenDefId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenIteratorObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenIteratorObj realised = (IGiKbGenIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGenDefIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
		Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
		List<IGiKbGenIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGenIteratorObj readGenIteratorByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		return( readGenIteratorByAltIdx( Name,
			ToolSetId,
			ScopeDefId,
			GenDefId,
			false ) );
	}

	@Override
	public IGiKbGenIteratorObj readGenIteratorByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId, boolean forceRead )
	{
		if( indexByAltIdx == null ) {
			indexByAltIdx = new HashMap< IGiKbGenItemByAltIdxKey,
				IGiKbGenIteratorObj >();
		}
		IGiKbGenItemByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( Name );
		key.setRequiredToolSetId( ToolSetId );
		key.setOptionalScopeDefId( ScopeDefId );
		key.setRequiredGenDefId( GenDefId );
		IGiKbGenIteratorObj obj = null;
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
				obj = (IGiKbGenIteratorObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbGenIteratorObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		return( readGenIteratorByGelExecIdx( GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId,
			false ) );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenIteratorByGelExecIdx";
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
		if( indexByGelExecIdx == null ) {
			indexByGelExecIdx = new HashMap< IGiKbGenItemByGelExecIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByGelExecIdx.containsKey( key ) ) {
			dict = indexByGelExecIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenIteratorObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenIteratorObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenIteratorObj realised = (IGiKbGenIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGelExecIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
		Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
		List<IGiKbGenIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		return( readGenIteratorByProbeIdx( ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId,
			false ) );
	}

	@Override
	public List<IGiKbGenIteratorObj> readGenIteratorByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId,
		boolean forceRead )
	{
		final String S_ProcName = "readGenIteratorByProbeIdx";
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
		if( indexByProbeIdx == null ) {
			indexByProbeIdx = new HashMap< IGiKbGenItemByProbeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByProbeIdx.containsKey( key ) ) {
			dict = indexByProbeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGenItemPKey, IGiKbGenIteratorObj>();
			IGiKbGenItemObj obj;
			IGiKbGenItem[] recList = schema.getGiKbBackingStore().getTableGenItem().readDerivedByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
			IGiKbGenItem rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGenIteratorObj)schema.getGenItemTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGenIteratorObj realised = (IGiKbGenIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByProbeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
		Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
		List<IGiKbGenIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGenIteratorObj readCachedGenIteratorByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenIteratorObj obj = null;
		IGiKbGenItemPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredCartridgeId( CartridgeId );
		pkey.setRequiredItemId( ItemId );
		obj = readCachedGenIterator( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGenIteratorObj> readCachedGenIteratorByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGenIteratorByTenantIdx";
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
				Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGenIteratorObj obj;
			Iterator<IGiKbGenIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
	public List<IGiKbGenIteratorObj> readCachedGenIteratorByCartIdx( long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "readCachedGenIteratorByCartIdx";
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>();
		if( indexByCartIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
			if( indexByCartIdx.containsKey( key ) ) {
				dict = indexByCartIdx.get( key );
				int len = dict.size();
				IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
				Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGenIteratorObj obj;
			Iterator<IGiKbGenIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
	public List<IGiKbGenIteratorObj> readCachedGenIteratorByRuleTypeIdx( short RuleTypeId )
	{
		final String S_ProcName = "readCachedGenIteratorByRuleTypeIdx";
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>();
		if( indexByRuleTypeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
			if( indexByRuleTypeIdx.containsKey( key ) ) {
				dict = indexByRuleTypeIdx.get( key );
				int len = dict.size();
				IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
				Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGenIteratorObj obj;
			Iterator<IGiKbGenIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
	public List<IGiKbGenIteratorObj> readCachedGenIteratorByToolSetIdx( short ToolSetId )
	{
		final String S_ProcName = "readCachedGenIteratorByToolSetIdx";
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>();
		if( indexByToolSetIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
			if( indexByToolSetIdx.containsKey( key ) ) {
				dict = indexByToolSetIdx.get( key );
				int len = dict.size();
				IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
				Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGenIteratorObj obj;
			Iterator<IGiKbGenIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
	public List<IGiKbGenIteratorObj> readCachedGenIteratorByScopeIdx( Short ScopeDefId )
	{
		final String S_ProcName = "readCachedGenIteratorByScopeIdx";
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>();
		if( indexByScopeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
			if( indexByScopeIdx.containsKey( key ) ) {
				dict = indexByScopeIdx.get( key );
				int len = dict.size();
				IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
				Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGenIteratorObj obj;
			Iterator<IGiKbGenIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
	public List<IGiKbGenIteratorObj> readCachedGenIteratorByGenDefIdx( short GenDefId )
	{
		final String S_ProcName = "readCachedGenIteratorByGenDefIdx";
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>();
		if( indexByGenDefIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
			if( indexByGenDefIdx.containsKey( key ) ) {
				dict = indexByGenDefIdx.get( key );
				int len = dict.size();
				IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
				Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGenIteratorObj obj;
			Iterator<IGiKbGenIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
	public IGiKbGenIteratorObj readCachedGenIteratorByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		IGiKbGenIteratorObj obj = null;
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
				Iterator<IGiKbGenIteratorObj> valIter = members.values().iterator();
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
			Iterator<IGiKbGenIteratorObj> valIter = members.values().iterator();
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
	public List<IGiKbGenIteratorObj> readCachedGenIteratorByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "readCachedGenIteratorByGelExecIdx";
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>();
		if( indexByGelExecIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
			if( indexByGelExecIdx.containsKey( key ) ) {
				dict = indexByGelExecIdx.get( key );
				int len = dict.size();
				IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
				Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGenIteratorObj obj;
			Iterator<IGiKbGenIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
	public List<IGiKbGenIteratorObj> readCachedGenIteratorByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "readCachedGenIteratorByProbeIdx";
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		ArrayList<IGiKbGenIteratorObj> arrayList = new ArrayList<IGiKbGenIteratorObj>();
		if( indexByProbeIdx != null ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict;
			if( indexByProbeIdx.containsKey( key ) ) {
				dict = indexByProbeIdx.get( key );
				int len = dict.size();
				IGiKbGenIteratorObj arr[] = new IGiKbGenIteratorObj[len];
				Iterator<IGiKbGenIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGenIteratorObj obj;
			Iterator<IGiKbGenIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGenIteratorObj> cmp = new Comparator<IGiKbGenIteratorObj>() {
			@Override
			public int compare( IGiKbGenIteratorObj lhs, IGiKbGenIteratorObj rhs ) {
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
	public void deepDisposeGenIteratorByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenIteratorObj obj = readCachedGenIteratorByItemIdIdx( TenantId,
				CartridgeId,
				ItemId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGenIteratorByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGenIteratorByTenantIdx";
		IGiKbGenIteratorObj obj;
		List<IGiKbGenIteratorObj> arrayList = readCachedGenIteratorByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGenIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenIteratorByCartIdx( long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "deepDisposeGenIteratorByCartIdx";
		IGiKbGenIteratorObj obj;
		List<IGiKbGenIteratorObj> arrayList = readCachedGenIteratorByCartIdx( TenantId,
				CartridgeId );
		if( arrayList != null )  {
			Iterator<IGiKbGenIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenIteratorByRuleTypeIdx( short RuleTypeId )
	{
		final String S_ProcName = "deepDisposeGenIteratorByRuleTypeIdx";
		IGiKbGenIteratorObj obj;
		List<IGiKbGenIteratorObj> arrayList = readCachedGenIteratorByRuleTypeIdx( RuleTypeId );
		if( arrayList != null )  {
			Iterator<IGiKbGenIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenIteratorByToolSetIdx( short ToolSetId )
	{
		final String S_ProcName = "deepDisposeGenIteratorByToolSetIdx";
		IGiKbGenIteratorObj obj;
		List<IGiKbGenIteratorObj> arrayList = readCachedGenIteratorByToolSetIdx( ToolSetId );
		if( arrayList != null )  {
			Iterator<IGiKbGenIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenIteratorByScopeIdx( Short ScopeDefId )
	{
		final String S_ProcName = "deepDisposeGenIteratorByScopeIdx";
		IGiKbGenIteratorObj obj;
		List<IGiKbGenIteratorObj> arrayList = readCachedGenIteratorByScopeIdx( ScopeDefId );
		if( arrayList != null )  {
			Iterator<IGiKbGenIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenIteratorByGenDefIdx( short GenDefId )
	{
		final String S_ProcName = "deepDisposeGenIteratorByGenDefIdx";
		IGiKbGenIteratorObj obj;
		List<IGiKbGenIteratorObj> arrayList = readCachedGenIteratorByGenDefIdx( GenDefId );
		if( arrayList != null )  {
			Iterator<IGiKbGenIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenIteratorByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		IGiKbGenIteratorObj obj = readCachedGenIteratorByAltIdx( Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGenIteratorByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "deepDisposeGenIteratorByGelExecIdx";
		IGiKbGenIteratorObj obj;
		List<IGiKbGenIteratorObj> arrayList = readCachedGenIteratorByGelExecIdx( GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
		if( arrayList != null )  {
			Iterator<IGiKbGenIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGenIteratorByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "deepDisposeGenIteratorByProbeIdx";
		IGiKbGenIteratorObj obj;
		List<IGiKbGenIteratorObj> arrayList = readCachedGenIteratorByProbeIdx( ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
		if( arrayList != null )  {
			Iterator<IGiKbGenIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbGenIteratorObj updateGenIterator( IGiKbGenIteratorObj Obj ) {
		IGiKbGenIteratorObj obj = Obj;
		schema.getGiKbBackingStore().getTableGenIterator().updateGenIterator( null,
			Obj.getGenIteratorRec() );
		if( Obj.getClassCode() == ((IGiKbSchemaObj)getSchema()).getGenIteratorTableObj().getClassCode() ) {
			obj = (IGiKbGenIteratorObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGenIterator( IGiKbGenIteratorObj Obj ) {
		IGiKbGenIteratorObj obj = Obj;
		schema.getGiKbBackingStore().getTableGenIterator().deleteGenIterator( null,
			obj.getGenIteratorRec() );
		Obj.forget();
	}

	@Override
	public void deleteGenIteratorByItemIdIdx( long TenantId,
		long CartridgeId,
		long ItemId )
	{
		IGiKbGenIteratorObj obj = readGenIterator(TenantId,
				CartridgeId,
				ItemId);
		if( obj != null ) {
			IGiKbGenIteratorEditObj editObj = (IGiKbGenIteratorEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGenIteratorEditObj)obj.beginEdit();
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
		deepDisposeGenIteratorByItemIdIdx( TenantId,
				CartridgeId,
				ItemId );
	}

	@Override
	public void deleteGenIteratorByTenantIdx( long TenantId )
	{
		IGiKbGenItemByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGenItemByTenantIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGenIteratorObj> iter = dict.values().iterator();
			IGiKbGenIteratorObj obj;
			List<IGiKbGenIteratorObj> toForget = new LinkedList<IGiKbGenIteratorObj>();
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
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByTenantIdx( null,
				TenantId );
		}
		deepDisposeGenIteratorByTenantIdx( TenantId );
	}

	@Override
	public void deleteGenIteratorByCartIdx( long TenantId,
		long CartridgeId )
	{
		IGiKbGenItemByCartIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		if( indexByCartIdx == null ) {
			indexByCartIdx = new HashMap< IGiKbGenItemByCartIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( indexByCartIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict = indexByCartIdx.get( key );
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByCartIdx( null,
				TenantId,
				CartridgeId );
			Iterator<IGiKbGenIteratorObj> iter = dict.values().iterator();
			IGiKbGenIteratorObj obj;
			List<IGiKbGenIteratorObj> toForget = new LinkedList<IGiKbGenIteratorObj>();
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
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByCartIdx( null,
				TenantId,
				CartridgeId );
		}
		deepDisposeGenIteratorByCartIdx( TenantId,
				CartridgeId );
	}

	@Override
	public void deleteGenIteratorByRuleTypeIdx( short RuleTypeId )
	{
		IGiKbGenItemByRuleTypeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( RuleTypeId );
		if( indexByRuleTypeIdx == null ) {
			indexByRuleTypeIdx = new HashMap< IGiKbGenItemByRuleTypeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( indexByRuleTypeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict = indexByRuleTypeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByRuleTypeIdx( null,
				RuleTypeId );
			Iterator<IGiKbGenIteratorObj> iter = dict.values().iterator();
			IGiKbGenIteratorObj obj;
			List<IGiKbGenIteratorObj> toForget = new LinkedList<IGiKbGenIteratorObj>();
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
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByRuleTypeIdx( null,
				RuleTypeId );
		}
		deepDisposeGenIteratorByRuleTypeIdx( RuleTypeId );
	}

	@Override
	public void deleteGenIteratorByToolSetIdx( short ToolSetId )
	{
		IGiKbGenItemByToolSetIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( ToolSetId );
		if( indexByToolSetIdx == null ) {
			indexByToolSetIdx = new HashMap< IGiKbGenItemByToolSetIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( indexByToolSetIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict = indexByToolSetIdx.get( key );
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByToolSetIdx( null,
				ToolSetId );
			Iterator<IGiKbGenIteratorObj> iter = dict.values().iterator();
			IGiKbGenIteratorObj obj;
			List<IGiKbGenIteratorObj> toForget = new LinkedList<IGiKbGenIteratorObj>();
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
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByToolSetIdx( null,
				ToolSetId );
		}
		deepDisposeGenIteratorByToolSetIdx( ToolSetId );
	}

	@Override
	public void deleteGenIteratorByScopeIdx( Short ScopeDefId )
	{
		IGiKbGenItemByScopeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( ScopeDefId );
		if( indexByScopeIdx == null ) {
			indexByScopeIdx = new HashMap< IGiKbGenItemByScopeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( indexByScopeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict = indexByScopeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByScopeIdx( null,
				ScopeDefId );
			Iterator<IGiKbGenIteratorObj> iter = dict.values().iterator();
			IGiKbGenIteratorObj obj;
			List<IGiKbGenIteratorObj> toForget = new LinkedList<IGiKbGenIteratorObj>();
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
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByScopeIdx( null,
				ScopeDefId );
		}
		deepDisposeGenIteratorByScopeIdx( ScopeDefId );
	}

	@Override
	public void deleteGenIteratorByGenDefIdx( short GenDefId )
	{
		IGiKbGenItemByGenDefIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( GenDefId );
		if( indexByGenDefIdx == null ) {
			indexByGenDefIdx = new HashMap< IGiKbGenItemByGenDefIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( indexByGenDefIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict = indexByGenDefIdx.get( key );
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByGenDefIdx( null,
				GenDefId );
			Iterator<IGiKbGenIteratorObj> iter = dict.values().iterator();
			IGiKbGenIteratorObj obj;
			List<IGiKbGenIteratorObj> toForget = new LinkedList<IGiKbGenIteratorObj>();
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
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByGenDefIdx( null,
				GenDefId );
		}
		deepDisposeGenIteratorByGenDefIdx( GenDefId );
	}

	@Override
	public void deleteGenIteratorByAltIdx( String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		if( indexByAltIdx == null ) {
			indexByAltIdx = new HashMap< IGiKbGenItemByAltIdxKey,
				IGiKbGenIteratorObj >();
		}
		IGiKbGenItemByAltIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( Name );
		key.setRequiredToolSetId( ToolSetId );
		key.setOptionalScopeDefId( ScopeDefId );
		key.setRequiredGenDefId( GenDefId );
		IGiKbGenIteratorObj obj = null;
		if( indexByAltIdx.containsKey( key ) ) {
			obj = indexByAltIdx.get( key );
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByAltIdx( null,
				Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByAltIdx( null,
				Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
		}
		deepDisposeGenIteratorByAltIdx( Name,
				ToolSetId,
				ScopeDefId,
				GenDefId );
	}

	@Override
	public void deleteGenIteratorByGelExecIdx( Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		IGiKbGenItemByGelExecIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		if( indexByGelExecIdx == null ) {
			indexByGelExecIdx = new HashMap< IGiKbGenItemByGelExecIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( indexByGelExecIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict = indexByGelExecIdx.get( key );
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
			Iterator<IGiKbGenIteratorObj> iter = dict.values().iterator();
			IGiKbGenIteratorObj obj;
			List<IGiKbGenIteratorObj> toForget = new LinkedList<IGiKbGenIteratorObj>();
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
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByGelExecIdx( null,
				GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
		}
		deepDisposeGenIteratorByGelExecIdx( GelExecutableTenantId,
				GelExecutableGelCacheId,
				GelExecutableId );
	}

	@Override
	public void deleteGenIteratorByProbeIdx( Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		IGiKbGenItemByProbeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		if( indexByProbeIdx == null ) {
			indexByProbeIdx = new HashMap< IGiKbGenItemByProbeIdxKey,
				Map< IGiKbGenItemPKey, IGiKbGenIteratorObj > >();
		}
		if( indexByProbeIdx.containsKey( key ) ) {
			Map<IGiKbGenItemPKey, IGiKbGenIteratorObj> dict = indexByProbeIdx.get( key );
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
			Iterator<IGiKbGenIteratorObj> iter = dict.values().iterator();
			IGiKbGenIteratorObj obj;
			List<IGiKbGenIteratorObj> toForget = new LinkedList<IGiKbGenIteratorObj>();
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
			schema.getGiKbBackingStore().getTableGenIterator().deleteGenIteratorByProbeIdx( null,
				ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
		}
		deepDisposeGenIteratorByProbeIdx( ProbeTenantId,
				ProbeCartridgeId,
				ProbeGenItemId );
	}
}
