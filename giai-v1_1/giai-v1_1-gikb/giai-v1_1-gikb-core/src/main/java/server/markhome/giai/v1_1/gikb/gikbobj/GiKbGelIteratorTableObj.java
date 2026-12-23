// Description: Java 25 Table Object implementation for GelIterator.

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

public class GiKbGelIteratorTableObj
	implements IGiKbGelIteratorTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGelIterator.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGelIterator.CLASS_CODE;
	private Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> members;
	private Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> allGelIterator;
	private Map< IGiKbGelInstructionByTenantIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > > indexByTenantIdx;
	private Map< IGiKbGelInstructionByGelCacheIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > > indexByGelCacheIdx;
	private Map< IGiKbGelInstructionByChainIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > > indexByChainIdx;
	private Map< IGiKbGelIteratorByBeforeIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > > indexByBeforeIdx;
	private Map< IGiKbGelIteratorByFirstIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > > indexByFirstIdx;
	private Map< IGiKbGelIteratorByEachIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > > indexByEachIdx;
	private Map< IGiKbGelIteratorByLastIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > > indexByLastIdx;
	private Map< IGiKbGelIteratorByLoneIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > > indexByLoneIdx;
	private Map< IGiKbGelIteratorByEmptyIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > > indexByEmptyIdx;
	public static String TABLE_NAME = "GelIterator";
	public static String TABLE_DBNAME = "geliter";

	public GiKbGelIteratorTableObj() {
		schema = null;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelIteratorObj>();
		allGelIterator = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByBeforeIdx = null;
		indexByFirstIdx = null;
		indexByEachIdx = null;
		indexByLastIdx = null;
		indexByLoneIdx = null;
		indexByEmptyIdx = null;
	}

	public GiKbGelIteratorTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelIteratorObj>();
		allGelIterator = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByBeforeIdx = null;
		indexByFirstIdx = null;
		indexByEachIdx = null;
		indexByLastIdx = null;
		indexByLoneIdx = null;
		indexByEmptyIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbGelIteratorTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbGelIteratorTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allGelIterator = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByBeforeIdx = null;
		indexByFirstIdx = null;
		indexByEachIdx = null;
		indexByLastIdx = null;
		indexByLoneIdx = null;
		indexByEmptyIdx = null;
		List<IGiKbGelIteratorObj> toForget = new LinkedList<IGiKbGelIteratorObj>();
		IGiKbGelIteratorObj cur = null;
		Iterator<IGiKbGelIteratorObj> iter = members.values().iterator();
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
	 *	GiKbGelIteratorObj.
	 */
	@Override
	public IGiKbGelIteratorObj newInstance() {
		IGiKbGelIteratorObj inst = new GiKbGelIteratorObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGelIteratorObj.
	 */
	@Override
	public IGiKbGelIteratorEditObj newEditInstance( IGiKbGelIteratorObj orig ) {
		IGiKbGelIteratorEditObj edit = new GiKbGelIteratorEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGelIteratorObj realiseGelIterator( IGiKbGelIteratorObj Obj ) {
		IGiKbGelIteratorObj obj = Obj;
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelIteratorObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGelIteratorObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					indexByGelCacheIdx.remove( keyGelCacheIdx );
				}
			}

			if( indexByChainIdx != null ) {
				IGiKbGelInstructionByChainIdxKey keyChainIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					indexByChainIdx.remove( keyChainIdx );
				}
			}

			if( indexByBeforeIdx != null ) {
				IGiKbGelIteratorByBeforeIdxKey keyBeforeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByBeforeIdxKey();
				keyBeforeIdx.setOptionalExpandBefore( keepObj.getOptionalExpandBefore() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapBeforeIdx = indexByBeforeIdx.get( keyBeforeIdx );
				if( mapBeforeIdx != null ) {
					mapBeforeIdx.remove( keepObj.getPKey() );
					if( mapBeforeIdx.size() <= 0 ) {
						indexByBeforeIdx.remove( keyBeforeIdx );
					}
				}
			}

			if( indexByFirstIdx != null ) {
				IGiKbGelIteratorByFirstIdxKey keyFirstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByFirstIdxKey();
				keyFirstIdx.setOptionalExpandFirst( keepObj.getOptionalExpandFirst() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapFirstIdx = indexByFirstIdx.get( keyFirstIdx );
				if( mapFirstIdx != null ) {
					mapFirstIdx.remove( keepObj.getPKey() );
					if( mapFirstIdx.size() <= 0 ) {
						indexByFirstIdx.remove( keyFirstIdx );
					}
				}
			}

			if( indexByEachIdx != null ) {
				IGiKbGelIteratorByEachIdxKey keyEachIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByEachIdxKey();
				keyEachIdx.setRequiredExpandEach( keepObj.getRequiredExpandEach() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapEachIdx = indexByEachIdx.get( keyEachIdx );
				if( mapEachIdx != null ) {
					mapEachIdx.remove( keepObj.getPKey() );
					if( mapEachIdx.size() <= 0 ) {
						indexByEachIdx.remove( keyEachIdx );
					}
				}
			}

			if( indexByLastIdx != null ) {
				IGiKbGelIteratorByLastIdxKey keyLastIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByLastIdxKey();
				keyLastIdx.setOptionalExpandLast( keepObj.getOptionalExpandLast() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapLastIdx = indexByLastIdx.get( keyLastIdx );
				if( mapLastIdx != null ) {
					mapLastIdx.remove( keepObj.getPKey() );
					if( mapLastIdx.size() <= 0 ) {
						indexByLastIdx.remove( keyLastIdx );
					}
				}
			}

			if( indexByLoneIdx != null ) {
				IGiKbGelIteratorByLoneIdxKey keyLoneIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByLoneIdxKey();
				keyLoneIdx.setOptionalExpandLone( keepObj.getOptionalExpandLone() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapLoneIdx = indexByLoneIdx.get( keyLoneIdx );
				if( mapLoneIdx != null ) {
					mapLoneIdx.remove( keepObj.getPKey() );
					if( mapLoneIdx.size() <= 0 ) {
						indexByLoneIdx.remove( keyLoneIdx );
					}
				}
			}

			if( indexByEmptyIdx != null ) {
				IGiKbGelIteratorByEmptyIdxKey keyEmptyIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByEmptyIdxKey();
				keyEmptyIdx.setOptionalExpandEmpty( keepObj.getOptionalExpandEmpty() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapEmptyIdx = indexByEmptyIdx.get( keyEmptyIdx );
				if( mapEmptyIdx != null ) {
					mapEmptyIdx.remove( keepObj.getPKey() );
					if( mapEmptyIdx.size() <= 0 ) {
						indexByEmptyIdx.remove( keyEmptyIdx );
					}
				}
			}
			// Keep passing the new object because it's the one with the record
			// that the base table needs to copy to the existing object from
			// the cache.
			keepObj = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().realiseGelInstruction( Obj );

			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					mapGelCacheIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByChainIdx != null ) {
				IGiKbGelInstructionByChainIdxKey keyChainIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByBeforeIdx != null ) {
				IGiKbGelIteratorByBeforeIdxKey keyBeforeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByBeforeIdxKey();
				keyBeforeIdx.setOptionalExpandBefore( keepObj.getOptionalExpandBefore() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapBeforeIdx = indexByBeforeIdx.get( keyBeforeIdx );
				if( mapBeforeIdx != null ) {
					mapBeforeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByFirstIdx != null ) {
				IGiKbGelIteratorByFirstIdxKey keyFirstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByFirstIdxKey();
				keyFirstIdx.setOptionalExpandFirst( keepObj.getOptionalExpandFirst() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapFirstIdx = indexByFirstIdx.get( keyFirstIdx );
				if( mapFirstIdx != null ) {
					mapFirstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByEachIdx != null ) {
				IGiKbGelIteratorByEachIdxKey keyEachIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByEachIdxKey();
				keyEachIdx.setRequiredExpandEach( keepObj.getRequiredExpandEach() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapEachIdx = indexByEachIdx.get( keyEachIdx );
				if( mapEachIdx != null ) {
					mapEachIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByLastIdx != null ) {
				IGiKbGelIteratorByLastIdxKey keyLastIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByLastIdxKey();
				keyLastIdx.setOptionalExpandLast( keepObj.getOptionalExpandLast() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapLastIdx = indexByLastIdx.get( keyLastIdx );
				if( mapLastIdx != null ) {
					mapLastIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByLoneIdx != null ) {
				IGiKbGelIteratorByLoneIdxKey keyLoneIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByLoneIdxKey();
				keyLoneIdx.setOptionalExpandLone( keepObj.getOptionalExpandLone() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapLoneIdx = indexByLoneIdx.get( keyLoneIdx );
				if( mapLoneIdx != null ) {
					mapLoneIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByEmptyIdx != null ) {
				IGiKbGelIteratorByEmptyIdxKey keyEmptyIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByEmptyIdxKey();
				keyEmptyIdx.setOptionalExpandEmpty( keepObj.getOptionalExpandEmpty() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapEmptyIdx = indexByEmptyIdx.get( keyEmptyIdx );
				if( mapEmptyIdx != null ) {
					mapEmptyIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGelIterator != null ) {
				allGelIterator.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().realiseGelInstruction( keepObj );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGelIterator != null ) {
				allGelIterator.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
				if( mapGelCacheIdx != null ) {
					mapGelCacheIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByChainIdx != null ) {
				IGiKbGelInstructionByChainIdxKey keyChainIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
				keyChainIdx.setOptionalChainInstTenantId( keepObj.getOptionalChainInstTenantId() );
				keyChainIdx.setOptionalChainInstGelCacheId( keepObj.getOptionalChainInstGelCacheId() );
				keyChainIdx.setOptionalChainInstGelInstId( keepObj.getOptionalChainInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByBeforeIdx != null ) {
				IGiKbGelIteratorByBeforeIdxKey keyBeforeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByBeforeIdxKey();
				keyBeforeIdx.setOptionalExpandBefore( keepObj.getOptionalExpandBefore() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapBeforeIdx = indexByBeforeIdx.get( keyBeforeIdx );
				if( mapBeforeIdx != null ) {
					mapBeforeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByFirstIdx != null ) {
				IGiKbGelIteratorByFirstIdxKey keyFirstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByFirstIdxKey();
				keyFirstIdx.setOptionalExpandFirst( keepObj.getOptionalExpandFirst() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapFirstIdx = indexByFirstIdx.get( keyFirstIdx );
				if( mapFirstIdx != null ) {
					mapFirstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByEachIdx != null ) {
				IGiKbGelIteratorByEachIdxKey keyEachIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByEachIdxKey();
				keyEachIdx.setRequiredExpandEach( keepObj.getRequiredExpandEach() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapEachIdx = indexByEachIdx.get( keyEachIdx );
				if( mapEachIdx != null ) {
					mapEachIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByLastIdx != null ) {
				IGiKbGelIteratorByLastIdxKey keyLastIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByLastIdxKey();
				keyLastIdx.setOptionalExpandLast( keepObj.getOptionalExpandLast() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapLastIdx = indexByLastIdx.get( keyLastIdx );
				if( mapLastIdx != null ) {
					mapLastIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByLoneIdx != null ) {
				IGiKbGelIteratorByLoneIdxKey keyLoneIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByLoneIdxKey();
				keyLoneIdx.setOptionalExpandLone( keepObj.getOptionalExpandLone() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapLoneIdx = indexByLoneIdx.get( keyLoneIdx );
				if( mapLoneIdx != null ) {
					mapLoneIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByEmptyIdx != null ) {
				IGiKbGelIteratorByEmptyIdxKey keyEmptyIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByEmptyIdxKey();
				keyEmptyIdx.setOptionalExpandEmpty( keepObj.getOptionalExpandEmpty() );
				Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj > mapEmptyIdx = indexByEmptyIdx.get( keyEmptyIdx );
				if( mapEmptyIdx != null ) {
					mapEmptyIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGelIteratorObj createGelIterator( IGiKbGelIteratorObj Obj ) {
		IGiKbGelIteratorObj obj = Obj;
		IGiKbGelIterator rec = obj.getGelIteratorRec();
		schema.getGiKbBackingStore().getTableGelIterator().createGelIterator(
			null,
			rec );
		obj.copyRecToPKey();
		if( obj.getClassCode() == runtimeClassCode ) {
			obj = (IGiKbGelIteratorObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGelIteratorObj readGelIterator( IGiKbGelInstructionPKey pkey ) {
		return( readGelIterator( pkey, false ) );
	}

	@Override
	public IGiKbGelIteratorObj readGelIterator( IGiKbGelInstructionPKey pkey, boolean forceRead ) {
		IGiKbGelIteratorObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGelIterator readRec = schema.getGiKbBackingStore().getTableGelIterator().readDerivedByPIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredGelCacheId(),
						pkey.getRequiredGelInstId() );
			if( readRec != null ) {
				obj = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGelIteratorObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGelIteratorObj readGelIterator( long TenantId,
		long GelCacheId,
		long GelInstId ) {
		return( readGelIterator( TenantId,
			GelCacheId,
			GelInstId, false ) );
	}

	@Override
	public IGiKbGelIteratorObj readGelIterator( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead ) {
		IGiKbGelIteratorObj obj = null;
		IGiKbGelIterator readRec = schema.getGiKbBackingStore().getTableGelIterator().readDerivedByPIdx( null,
			TenantId,
			GelCacheId,
			GelInstId );
		if( readRec != null ) {
				obj = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGelIteratorObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGelIteratorObj readCachedGelIterator( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelIteratorObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGelIterator( IGiKbGelIteratorObj obj )
	{
		final String S_ProcName = "GiKbGelIteratorTableObj.reallyDeepDisposeGelIterator() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelIteratorObj existing = readCachedGelIterator( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbGelIteratorByBeforeIdxKey keyBeforeIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByBeforeIdxKey();
		keyBeforeIdx.setOptionalExpandBefore( existing.getOptionalExpandBefore() );

		IGiKbGelIteratorByFirstIdxKey keyFirstIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByFirstIdxKey();
		keyFirstIdx.setOptionalExpandFirst( existing.getOptionalExpandFirst() );

		IGiKbGelIteratorByEachIdxKey keyEachIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByEachIdxKey();
		keyEachIdx.setRequiredExpandEach( existing.getRequiredExpandEach() );

		IGiKbGelIteratorByLastIdxKey keyLastIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByLastIdxKey();
		keyLastIdx.setOptionalExpandLast( existing.getOptionalExpandLast() );

		IGiKbGelIteratorByLoneIdxKey keyLoneIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByLoneIdxKey();
		keyLoneIdx.setOptionalExpandLone( existing.getOptionalExpandLone() );

		IGiKbGelIteratorByEmptyIdxKey keyEmptyIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByEmptyIdxKey();
		keyEmptyIdx.setOptionalExpandEmpty( existing.getOptionalExpandEmpty() );



		if( indexByBeforeIdx != null ) {
			if( indexByBeforeIdx.containsKey( keyBeforeIdx ) ) {
				indexByBeforeIdx.get( keyBeforeIdx ).remove( pkey );
				if( indexByBeforeIdx.get( keyBeforeIdx ).size() <= 0 ) {
					indexByBeforeIdx.remove( keyBeforeIdx );
				}
			}
		}

		if( indexByFirstIdx != null ) {
			if( indexByFirstIdx.containsKey( keyFirstIdx ) ) {
				indexByFirstIdx.get( keyFirstIdx ).remove( pkey );
				if( indexByFirstIdx.get( keyFirstIdx ).size() <= 0 ) {
					indexByFirstIdx.remove( keyFirstIdx );
				}
			}
		}

		if( indexByEachIdx != null ) {
			if( indexByEachIdx.containsKey( keyEachIdx ) ) {
				indexByEachIdx.get( keyEachIdx ).remove( pkey );
				if( indexByEachIdx.get( keyEachIdx ).size() <= 0 ) {
					indexByEachIdx.remove( keyEachIdx );
				}
			}
		}

		if( indexByLastIdx != null ) {
			if( indexByLastIdx.containsKey( keyLastIdx ) ) {
				indexByLastIdx.get( keyLastIdx ).remove( pkey );
				if( indexByLastIdx.get( keyLastIdx ).size() <= 0 ) {
					indexByLastIdx.remove( keyLastIdx );
				}
			}
		}

		if( indexByLoneIdx != null ) {
			if( indexByLoneIdx.containsKey( keyLoneIdx ) ) {
				indexByLoneIdx.get( keyLoneIdx ).remove( pkey );
				if( indexByLoneIdx.get( keyLoneIdx ).size() <= 0 ) {
					indexByLoneIdx.remove( keyLoneIdx );
				}
			}
		}

		if( indexByEmptyIdx != null ) {
			if( indexByEmptyIdx.containsKey( keyEmptyIdx ) ) {
				indexByEmptyIdx.get( keyEmptyIdx ).remove( pkey );
				if( indexByEmptyIdx.get( keyEmptyIdx ).size() <= 0 ) {
					indexByEmptyIdx.remove( keyEmptyIdx );
				}
			}
		}


		schema.getGelInstructionTableObj().reallyDeepDisposeGelInstruction( obj );
	}
	@Override
	public void deepDisposeGelIterator( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelIteratorObj obj = readCachedGelIterator( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGelIteratorObj lockGelIterator( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelIteratorObj locked = null;
		IGiKbGelIterator lockRec = schema.getGiKbBackingStore().getTableGelIterator().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().constructByClassCode( lockRec.getClassCode() );
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGelIteratorObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGelIterator", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGelIteratorObj> readAllGelIterator() {
		return( readAllGelIterator( false ) );
	}

	@Override
	public List<IGiKbGelIteratorObj> readAllGelIterator( boolean forceRead ) {
		final String S_ProcName = "readAllGelIterator";
		if( ( allGelIterator == null ) || forceRead ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> map = new HashMap<IGiKbGelInstructionPKey,IGiKbGelIteratorObj>();
			allGelIterator = map;
			IGiKbGelIterator[] recList = schema.getGiKbBackingStore().getTableGelIterator().readAllDerived( null );
			IGiKbGelIterator rec;
			IGiKbGelIteratorObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelIteratorObj realised = (IGiKbGelIteratorObj)obj.realise();
			}
		}
		int len = allGelIterator.size();
		IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
		Iterator<IGiKbGelIteratorObj> valIter = allGelIterator.values().iterator();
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
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readCachedAllGelIterator() {
		final String S_ProcName = "readCachedAllGelIterator";
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>();
		if( allGelIterator != null ) {
			int len = allGelIterator.size();
			IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
			Iterator<IGiKbGelIteratorObj> valIter = allGelIterator.values().iterator();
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
		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbGelIteratorObj readGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		return( readGelIteratorByPIdx( TenantId,
			GelCacheId,
			GelInstId,
			false ) );
	}

	@Override
	public IGiKbGelIteratorObj readGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead )
	{
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		IGiKbGelIteratorObj obj = readGelIterator( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByTenantIdx( long TenantId )
	{
		return( readGelIteratorByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelIteratorByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelIteratorObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelIteratorObj realised = (IGiKbGelIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
		Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		return( readGelIteratorByGelCacheIdx( TenantId,
			GelCacheId,
			false ) );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelIteratorByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByGelCacheIdx.containsKey( key ) ) {
			dict = indexByGelCacheIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelIteratorObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelIteratorObj realised = (IGiKbGelIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGelCacheIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
		Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		return( readGelIteratorByChainIdx( ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelIteratorByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByChainIdx.containsKey( key ) ) {
			dict = indexByChainIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelIteratorObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelIteratorObj realised = (IGiKbGelIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByChainIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
		Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByBeforeIdx( String ExpandBefore )
	{
		return( readGelIteratorByBeforeIdx( ExpandBefore,
			false ) );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByBeforeIdx( String ExpandBefore,
		boolean forceRead )
	{
		final String S_ProcName = "readGelIteratorByBeforeIdx";
		IGiKbGelIteratorByBeforeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByBeforeIdxKey();
		key.setOptionalExpandBefore( ExpandBefore );
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
		if( indexByBeforeIdx == null ) {
			indexByBeforeIdx = new HashMap< IGiKbGelIteratorByBeforeIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByBeforeIdx.containsKey( key ) ) {
			dict = indexByBeforeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelIteratorObj>();
			IGiKbGelIteratorObj obj;
			IGiKbGelIterator[] recList = schema.getGiKbBackingStore().getTableGelIterator().readDerivedByBeforeIdx( null,
				ExpandBefore );
			IGiKbGelIterator rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelIteratorObj realised = (IGiKbGelIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByBeforeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
		Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByFirstIdx( String ExpandFirst )
	{
		return( readGelIteratorByFirstIdx( ExpandFirst,
			false ) );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByFirstIdx( String ExpandFirst,
		boolean forceRead )
	{
		final String S_ProcName = "readGelIteratorByFirstIdx";
		IGiKbGelIteratorByFirstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByFirstIdxKey();
		key.setOptionalExpandFirst( ExpandFirst );
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
		if( indexByFirstIdx == null ) {
			indexByFirstIdx = new HashMap< IGiKbGelIteratorByFirstIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByFirstIdx.containsKey( key ) ) {
			dict = indexByFirstIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelIteratorObj>();
			IGiKbGelIteratorObj obj;
			IGiKbGelIterator[] recList = schema.getGiKbBackingStore().getTableGelIterator().readDerivedByFirstIdx( null,
				ExpandFirst );
			IGiKbGelIterator rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelIteratorObj realised = (IGiKbGelIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByFirstIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
		Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByEachIdx( String ExpandEach )
	{
		return( readGelIteratorByEachIdx( ExpandEach,
			false ) );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByEachIdx( String ExpandEach,
		boolean forceRead )
	{
		final String S_ProcName = "readGelIteratorByEachIdx";
		IGiKbGelIteratorByEachIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByEachIdxKey();
		key.setRequiredExpandEach( ExpandEach );
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
		if( indexByEachIdx == null ) {
			indexByEachIdx = new HashMap< IGiKbGelIteratorByEachIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByEachIdx.containsKey( key ) ) {
			dict = indexByEachIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelIteratorObj>();
			IGiKbGelIteratorObj obj;
			IGiKbGelIterator[] recList = schema.getGiKbBackingStore().getTableGelIterator().readDerivedByEachIdx( null,
				ExpandEach );
			IGiKbGelIterator rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelIteratorObj realised = (IGiKbGelIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByEachIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
		Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByLastIdx( String ExpandLast )
	{
		return( readGelIteratorByLastIdx( ExpandLast,
			false ) );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByLastIdx( String ExpandLast,
		boolean forceRead )
	{
		final String S_ProcName = "readGelIteratorByLastIdx";
		IGiKbGelIteratorByLastIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByLastIdxKey();
		key.setOptionalExpandLast( ExpandLast );
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
		if( indexByLastIdx == null ) {
			indexByLastIdx = new HashMap< IGiKbGelIteratorByLastIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByLastIdx.containsKey( key ) ) {
			dict = indexByLastIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelIteratorObj>();
			IGiKbGelIteratorObj obj;
			IGiKbGelIterator[] recList = schema.getGiKbBackingStore().getTableGelIterator().readDerivedByLastIdx( null,
				ExpandLast );
			IGiKbGelIterator rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelIteratorObj realised = (IGiKbGelIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByLastIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
		Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByLoneIdx( String ExpandLone )
	{
		return( readGelIteratorByLoneIdx( ExpandLone,
			false ) );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByLoneIdx( String ExpandLone,
		boolean forceRead )
	{
		final String S_ProcName = "readGelIteratorByLoneIdx";
		IGiKbGelIteratorByLoneIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByLoneIdxKey();
		key.setOptionalExpandLone( ExpandLone );
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
		if( indexByLoneIdx == null ) {
			indexByLoneIdx = new HashMap< IGiKbGelIteratorByLoneIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByLoneIdx.containsKey( key ) ) {
			dict = indexByLoneIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelIteratorObj>();
			IGiKbGelIteratorObj obj;
			IGiKbGelIterator[] recList = schema.getGiKbBackingStore().getTableGelIterator().readDerivedByLoneIdx( null,
				ExpandLone );
			IGiKbGelIterator rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelIteratorObj realised = (IGiKbGelIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByLoneIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
		Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByEmptyIdx( String ExpandEmpty )
	{
		return( readGelIteratorByEmptyIdx( ExpandEmpty,
			false ) );
	}

	@Override
	public List<IGiKbGelIteratorObj> readGelIteratorByEmptyIdx( String ExpandEmpty,
		boolean forceRead )
	{
		final String S_ProcName = "readGelIteratorByEmptyIdx";
		IGiKbGelIteratorByEmptyIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByEmptyIdxKey();
		key.setOptionalExpandEmpty( ExpandEmpty );
		Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
		if( indexByEmptyIdx == null ) {
			indexByEmptyIdx = new HashMap< IGiKbGelIteratorByEmptyIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( ( ! forceRead ) && indexByEmptyIdx.containsKey( key ) ) {
			dict = indexByEmptyIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelIteratorObj>();
			IGiKbGelIteratorObj obj;
			IGiKbGelIterator[] recList = schema.getGiKbBackingStore().getTableGelIterator().readDerivedByEmptyIdx( null,
				ExpandEmpty );
			IGiKbGelIterator rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelIteratorObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelIteratorObj realised = (IGiKbGelIteratorObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByEmptyIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
		Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbGelIteratorObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGelIteratorObj readCachedGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelIteratorObj obj = null;
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		obj = readCachedGelIterator( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGelIteratorObj> readCachedGelIteratorByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGelIteratorByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
				Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGelIteratorObj obj;
			Iterator<IGiKbGelIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readCachedGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "readCachedGelIteratorByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>();
		if( indexByGelCacheIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
			if( indexByGelCacheIdx.containsKey( key ) ) {
				dict = indexByGelCacheIdx.get( key );
				int len = dict.size();
				IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
				Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGelIteratorObj obj;
			Iterator<IGiKbGelIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readCachedGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "readCachedGelIteratorByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>();
		if( indexByChainIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
			if( indexByChainIdx.containsKey( key ) ) {
				dict = indexByChainIdx.get( key );
				int len = dict.size();
				IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
				Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGelIteratorObj obj;
			Iterator<IGiKbGelIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readCachedGelIteratorByBeforeIdx( String ExpandBefore )
	{
		final String S_ProcName = "readCachedGelIteratorByBeforeIdx";
		IGiKbGelIteratorByBeforeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByBeforeIdxKey();
		key.setOptionalExpandBefore( ExpandBefore );
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>();
		if( indexByBeforeIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
			if( indexByBeforeIdx.containsKey( key ) ) {
				dict = indexByBeforeIdx.get( key );
				int len = dict.size();
				IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
				Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGelIteratorObj obj;
			Iterator<IGiKbGelIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readCachedGelIteratorByFirstIdx( String ExpandFirst )
	{
		final String S_ProcName = "readCachedGelIteratorByFirstIdx";
		IGiKbGelIteratorByFirstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByFirstIdxKey();
		key.setOptionalExpandFirst( ExpandFirst );
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>();
		if( indexByFirstIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
			if( indexByFirstIdx.containsKey( key ) ) {
				dict = indexByFirstIdx.get( key );
				int len = dict.size();
				IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
				Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGelIteratorObj obj;
			Iterator<IGiKbGelIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readCachedGelIteratorByEachIdx( String ExpandEach )
	{
		final String S_ProcName = "readCachedGelIteratorByEachIdx";
		IGiKbGelIteratorByEachIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByEachIdxKey();
		key.setRequiredExpandEach( ExpandEach );
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>();
		if( indexByEachIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
			if( indexByEachIdx.containsKey( key ) ) {
				dict = indexByEachIdx.get( key );
				int len = dict.size();
				IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
				Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGelIteratorObj obj;
			Iterator<IGiKbGelIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readCachedGelIteratorByLastIdx( String ExpandLast )
	{
		final String S_ProcName = "readCachedGelIteratorByLastIdx";
		IGiKbGelIteratorByLastIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByLastIdxKey();
		key.setOptionalExpandLast( ExpandLast );
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>();
		if( indexByLastIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
			if( indexByLastIdx.containsKey( key ) ) {
				dict = indexByLastIdx.get( key );
				int len = dict.size();
				IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
				Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGelIteratorObj obj;
			Iterator<IGiKbGelIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readCachedGelIteratorByLoneIdx( String ExpandLone )
	{
		final String S_ProcName = "readCachedGelIteratorByLoneIdx";
		IGiKbGelIteratorByLoneIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByLoneIdxKey();
		key.setOptionalExpandLone( ExpandLone );
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>();
		if( indexByLoneIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
			if( indexByLoneIdx.containsKey( key ) ) {
				dict = indexByLoneIdx.get( key );
				int len = dict.size();
				IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
				Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGelIteratorObj obj;
			Iterator<IGiKbGelIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public List<IGiKbGelIteratorObj> readCachedGelIteratorByEmptyIdx( String ExpandEmpty )
	{
		final String S_ProcName = "readCachedGelIteratorByEmptyIdx";
		IGiKbGelIteratorByEmptyIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByEmptyIdxKey();
		key.setOptionalExpandEmpty( ExpandEmpty );
		ArrayList<IGiKbGelIteratorObj> arrayList = new ArrayList<IGiKbGelIteratorObj>();
		if( indexByEmptyIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict;
			if( indexByEmptyIdx.containsKey( key ) ) {
				dict = indexByEmptyIdx.get( key );
				int len = dict.size();
				IGiKbGelIteratorObj arr[] = new IGiKbGelIteratorObj[len];
				Iterator<IGiKbGelIteratorObj> valIter = dict.values().iterator();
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
			IGiKbGelIteratorObj obj;
			Iterator<IGiKbGelIteratorObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelIteratorObj> cmp = new Comparator<IGiKbGelIteratorObj>() {
			@Override
			public int compare( IGiKbGelIteratorObj lhs, IGiKbGelIteratorObj rhs ) {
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
					IGiKbGelInstructionPKey lhsPKey = lhs.getPKey();
					IGiKbGelInstructionPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public void deepDisposeGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelIteratorObj obj = readCachedGelIteratorByPIdx( TenantId,
				GelCacheId,
				GelInstId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGelIteratorByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGelIteratorByTenantIdx";
		IGiKbGelIteratorObj obj;
		List<IGiKbGelIteratorObj> arrayList = readCachedGelIteratorByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGelIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "deepDisposeGelIteratorByGelCacheIdx";
		IGiKbGelIteratorObj obj;
		List<IGiKbGelIteratorObj> arrayList = readCachedGelIteratorByGelCacheIdx( TenantId,
				GelCacheId );
		if( arrayList != null )  {
			Iterator<IGiKbGelIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "deepDisposeGelIteratorByChainIdx";
		IGiKbGelIteratorObj obj;
		List<IGiKbGelIteratorObj> arrayList = readCachedGelIteratorByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelIteratorByBeforeIdx( String ExpandBefore )
	{
		final String S_ProcName = "deepDisposeGelIteratorByBeforeIdx";
		IGiKbGelIteratorObj obj;
		List<IGiKbGelIteratorObj> arrayList = readCachedGelIteratorByBeforeIdx( ExpandBefore );
		if( arrayList != null )  {
			Iterator<IGiKbGelIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelIteratorByFirstIdx( String ExpandFirst )
	{
		final String S_ProcName = "deepDisposeGelIteratorByFirstIdx";
		IGiKbGelIteratorObj obj;
		List<IGiKbGelIteratorObj> arrayList = readCachedGelIteratorByFirstIdx( ExpandFirst );
		if( arrayList != null )  {
			Iterator<IGiKbGelIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelIteratorByEachIdx( String ExpandEach )
	{
		final String S_ProcName = "deepDisposeGelIteratorByEachIdx";
		IGiKbGelIteratorObj obj;
		List<IGiKbGelIteratorObj> arrayList = readCachedGelIteratorByEachIdx( ExpandEach );
		if( arrayList != null )  {
			Iterator<IGiKbGelIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelIteratorByLastIdx( String ExpandLast )
	{
		final String S_ProcName = "deepDisposeGelIteratorByLastIdx";
		IGiKbGelIteratorObj obj;
		List<IGiKbGelIteratorObj> arrayList = readCachedGelIteratorByLastIdx( ExpandLast );
		if( arrayList != null )  {
			Iterator<IGiKbGelIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelIteratorByLoneIdx( String ExpandLone )
	{
		final String S_ProcName = "deepDisposeGelIteratorByLoneIdx";
		IGiKbGelIteratorObj obj;
		List<IGiKbGelIteratorObj> arrayList = readCachedGelIteratorByLoneIdx( ExpandLone );
		if( arrayList != null )  {
			Iterator<IGiKbGelIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelIteratorByEmptyIdx( String ExpandEmpty )
	{
		final String S_ProcName = "deepDisposeGelIteratorByEmptyIdx";
		IGiKbGelIteratorObj obj;
		List<IGiKbGelIteratorObj> arrayList = readCachedGelIteratorByEmptyIdx( ExpandEmpty );
		if( arrayList != null )  {
			Iterator<IGiKbGelIteratorObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbGelIteratorObj updateGelIterator( IGiKbGelIteratorObj Obj ) {
		IGiKbGelIteratorObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelIterator().updateGelIterator( null,
			Obj.getGelIteratorRec() );
		if( Obj.getClassCode() == ((IGiKbSchemaObj)getSchema()).getGelIteratorTableObj().getClassCode() ) {
			obj = (IGiKbGelIteratorObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGelIterator( IGiKbGelIteratorObj Obj ) {
		IGiKbGelIteratorObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelIterator().deleteGelIterator( null,
			obj.getGelIteratorRec() );
		Obj.forget();
	}

	@Override
	public void deleteGelIteratorByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelIteratorObj obj = readGelIterator(TenantId,
				GelCacheId,
				GelInstId);
		if( obj != null ) {
			IGiKbGelIteratorEditObj editObj = (IGiKbGelIteratorEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGelIteratorEditObj)obj.beginEdit();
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
		deepDisposeGelIteratorByPIdx( TenantId,
				GelCacheId,
				GelInstId );
	}

	@Override
	public void deleteGelIteratorByTenantIdx( long TenantId )
	{
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGelIteratorObj> iter = dict.values().iterator();
			IGiKbGelIteratorObj obj;
			List<IGiKbGelIteratorObj> toForget = new LinkedList<IGiKbGelIteratorObj>();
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
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByTenantIdx( null,
				TenantId );
		}
		deepDisposeGelIteratorByTenantIdx( TenantId );
	}

	@Override
	public void deleteGelIteratorByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( indexByGelCacheIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict = indexByGelCacheIdx.get( key );
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			Iterator<IGiKbGelIteratorObj> iter = dict.values().iterator();
			IGiKbGelIteratorObj obj;
			List<IGiKbGelIteratorObj> toForget = new LinkedList<IGiKbGelIteratorObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByGelCacheIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByGelCacheIdx( null,
				TenantId,
				GelCacheId );
		}
		deepDisposeGelIteratorByGelCacheIdx( TenantId,
				GelCacheId );
	}

	@Override
	public void deleteGelIteratorByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( indexByChainIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict = indexByChainIdx.get( key );
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			Iterator<IGiKbGelIteratorObj> iter = dict.values().iterator();
			IGiKbGelIteratorObj obj;
			List<IGiKbGelIteratorObj> toForget = new LinkedList<IGiKbGelIteratorObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByChainIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		}
		deepDisposeGelIteratorByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
	}

	@Override
	public void deleteGelIteratorByBeforeIdx( String ExpandBefore )
	{
		IGiKbGelIteratorByBeforeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByBeforeIdxKey();
		key.setOptionalExpandBefore( ExpandBefore );
		if( indexByBeforeIdx == null ) {
			indexByBeforeIdx = new HashMap< IGiKbGelIteratorByBeforeIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( indexByBeforeIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict = indexByBeforeIdx.get( key );
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByBeforeIdx( null,
				ExpandBefore );
			Iterator<IGiKbGelIteratorObj> iter = dict.values().iterator();
			IGiKbGelIteratorObj obj;
			List<IGiKbGelIteratorObj> toForget = new LinkedList<IGiKbGelIteratorObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByBeforeIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByBeforeIdx( null,
				ExpandBefore );
		}
		deepDisposeGelIteratorByBeforeIdx( ExpandBefore );
	}

	@Override
	public void deleteGelIteratorByFirstIdx( String ExpandFirst )
	{
		IGiKbGelIteratorByFirstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByFirstIdxKey();
		key.setOptionalExpandFirst( ExpandFirst );
		if( indexByFirstIdx == null ) {
			indexByFirstIdx = new HashMap< IGiKbGelIteratorByFirstIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( indexByFirstIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict = indexByFirstIdx.get( key );
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByFirstIdx( null,
				ExpandFirst );
			Iterator<IGiKbGelIteratorObj> iter = dict.values().iterator();
			IGiKbGelIteratorObj obj;
			List<IGiKbGelIteratorObj> toForget = new LinkedList<IGiKbGelIteratorObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByFirstIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByFirstIdx( null,
				ExpandFirst );
		}
		deepDisposeGelIteratorByFirstIdx( ExpandFirst );
	}

	@Override
	public void deleteGelIteratorByEachIdx( String ExpandEach )
	{
		IGiKbGelIteratorByEachIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByEachIdxKey();
		key.setRequiredExpandEach( ExpandEach );
		if( indexByEachIdx == null ) {
			indexByEachIdx = new HashMap< IGiKbGelIteratorByEachIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( indexByEachIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict = indexByEachIdx.get( key );
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByEachIdx( null,
				ExpandEach );
			Iterator<IGiKbGelIteratorObj> iter = dict.values().iterator();
			IGiKbGelIteratorObj obj;
			List<IGiKbGelIteratorObj> toForget = new LinkedList<IGiKbGelIteratorObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByEachIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByEachIdx( null,
				ExpandEach );
		}
		deepDisposeGelIteratorByEachIdx( ExpandEach );
	}

	@Override
	public void deleteGelIteratorByLastIdx( String ExpandLast )
	{
		IGiKbGelIteratorByLastIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByLastIdxKey();
		key.setOptionalExpandLast( ExpandLast );
		if( indexByLastIdx == null ) {
			indexByLastIdx = new HashMap< IGiKbGelIteratorByLastIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( indexByLastIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict = indexByLastIdx.get( key );
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByLastIdx( null,
				ExpandLast );
			Iterator<IGiKbGelIteratorObj> iter = dict.values().iterator();
			IGiKbGelIteratorObj obj;
			List<IGiKbGelIteratorObj> toForget = new LinkedList<IGiKbGelIteratorObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByLastIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByLastIdx( null,
				ExpandLast );
		}
		deepDisposeGelIteratorByLastIdx( ExpandLast );
	}

	@Override
	public void deleteGelIteratorByLoneIdx( String ExpandLone )
	{
		IGiKbGelIteratorByLoneIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByLoneIdxKey();
		key.setOptionalExpandLone( ExpandLone );
		if( indexByLoneIdx == null ) {
			indexByLoneIdx = new HashMap< IGiKbGelIteratorByLoneIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( indexByLoneIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict = indexByLoneIdx.get( key );
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByLoneIdx( null,
				ExpandLone );
			Iterator<IGiKbGelIteratorObj> iter = dict.values().iterator();
			IGiKbGelIteratorObj obj;
			List<IGiKbGelIteratorObj> toForget = new LinkedList<IGiKbGelIteratorObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByLoneIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByLoneIdx( null,
				ExpandLone );
		}
		deepDisposeGelIteratorByLoneIdx( ExpandLone );
	}

	@Override
	public void deleteGelIteratorByEmptyIdx( String ExpandEmpty )
	{
		IGiKbGelIteratorByEmptyIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelIterator().newByEmptyIdxKey();
		key.setOptionalExpandEmpty( ExpandEmpty );
		if( indexByEmptyIdx == null ) {
			indexByEmptyIdx = new HashMap< IGiKbGelIteratorByEmptyIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelIteratorObj > >();
		}
		if( indexByEmptyIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelIteratorObj> dict = indexByEmptyIdx.get( key );
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByEmptyIdx( null,
				ExpandEmpty );
			Iterator<IGiKbGelIteratorObj> iter = dict.values().iterator();
			IGiKbGelIteratorObj obj;
			List<IGiKbGelIteratorObj> toForget = new LinkedList<IGiKbGelIteratorObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByEmptyIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelIterator().deleteGelIteratorByEmptyIdx( null,
				ExpandEmpty );
		}
		deepDisposeGelIteratorByEmptyIdx( ExpandEmpty );
	}
}
