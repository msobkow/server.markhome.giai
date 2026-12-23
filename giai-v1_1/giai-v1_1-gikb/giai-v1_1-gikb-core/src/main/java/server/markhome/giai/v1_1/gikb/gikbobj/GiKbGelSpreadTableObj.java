// Description: Java 25 Table Object implementation for GelSpread.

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

public class GiKbGelSpreadTableObj
	implements IGiKbGelSpreadTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGelSpread.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGelSpread.CLASS_CODE;
	private Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> members;
	private Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> allGelSpread;
	private Map< IGiKbGelInstructionByTenantIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > > indexByTenantIdx;
	private Map< IGiKbGelInstructionByGelCacheIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > > indexByGelCacheIdx;
	private Map< IGiKbGelInstructionByChainIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > > indexByChainIdx;
	private Map< IGiKbGelSpreadByBetweenIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > > indexByBetweenIdx;
	private Map< IGiKbGelSpreadByBeforeIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > > indexByBeforeIdx;
	private Map< IGiKbGelSpreadByFirstIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > > indexByFirstIdx;
	private Map< IGiKbGelSpreadByEachIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > > indexByEachIdx;
	private Map< IGiKbGelSpreadByLastIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > > indexByLastIdx;
	private Map< IGiKbGelSpreadByLoneIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > > indexByLoneIdx;
	private Map< IGiKbGelSpreadByEmptyIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > > indexByEmptyIdx;
	public static String TABLE_NAME = "GelSpread";
	public static String TABLE_DBNAME = "gelspred";

	public GiKbGelSpreadTableObj() {
		schema = null;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelSpreadObj>();
		allGelSpread = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByBetweenIdx = null;
		indexByBeforeIdx = null;
		indexByFirstIdx = null;
		indexByEachIdx = null;
		indexByLastIdx = null;
		indexByLoneIdx = null;
		indexByEmptyIdx = null;
	}

	public GiKbGelSpreadTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelSpreadObj>();
		allGelSpread = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByBetweenIdx = null;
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
		return GiKbGelSpreadTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbGelSpreadTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allGelSpread = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByBetweenIdx = null;
		indexByBeforeIdx = null;
		indexByFirstIdx = null;
		indexByEachIdx = null;
		indexByLastIdx = null;
		indexByLoneIdx = null;
		indexByEmptyIdx = null;
		List<IGiKbGelSpreadObj> toForget = new LinkedList<IGiKbGelSpreadObj>();
		IGiKbGelSpreadObj cur = null;
		Iterator<IGiKbGelSpreadObj> iter = members.values().iterator();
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
	 *	GiKbGelSpreadObj.
	 */
	@Override
	public IGiKbGelSpreadObj newInstance() {
		IGiKbGelSpreadObj inst = new GiKbGelSpreadObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGelSpreadObj.
	 */
	@Override
	public IGiKbGelSpreadEditObj newEditInstance( IGiKbGelSpreadObj orig ) {
		IGiKbGelSpreadEditObj edit = new GiKbGelSpreadEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGelSpreadObj realiseGelSpread( IGiKbGelSpreadObj Obj ) {
		IGiKbGelSpreadObj obj = Obj;
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelSpreadObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGelSpreadObj existingObj = members.get( pkey );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					indexByChainIdx.remove( keyChainIdx );
				}
			}

			if( indexByBetweenIdx != null ) {
				IGiKbGelSpreadByBetweenIdxKey keyBetweenIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByBetweenIdxKey();
				keyBetweenIdx.setOptionalExpandBetween( keepObj.getOptionalExpandBetween() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapBetweenIdx = indexByBetweenIdx.get( keyBetweenIdx );
				if( mapBetweenIdx != null ) {
					mapBetweenIdx.remove( keepObj.getPKey() );
					if( mapBetweenIdx.size() <= 0 ) {
						indexByBetweenIdx.remove( keyBetweenIdx );
					}
				}
			}

			if( indexByBeforeIdx != null ) {
				IGiKbGelSpreadByBeforeIdxKey keyBeforeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByBeforeIdxKey();
				keyBeforeIdx.setOptionalExpandBefore( keepObj.getOptionalExpandBefore() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapBeforeIdx = indexByBeforeIdx.get( keyBeforeIdx );
				if( mapBeforeIdx != null ) {
					mapBeforeIdx.remove( keepObj.getPKey() );
					if( mapBeforeIdx.size() <= 0 ) {
						indexByBeforeIdx.remove( keyBeforeIdx );
					}
				}
			}

			if( indexByFirstIdx != null ) {
				IGiKbGelSpreadByFirstIdxKey keyFirstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByFirstIdxKey();
				keyFirstIdx.setOptionalExpandFirst( keepObj.getOptionalExpandFirst() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapFirstIdx = indexByFirstIdx.get( keyFirstIdx );
				if( mapFirstIdx != null ) {
					mapFirstIdx.remove( keepObj.getPKey() );
					if( mapFirstIdx.size() <= 0 ) {
						indexByFirstIdx.remove( keyFirstIdx );
					}
				}
			}

			if( indexByEachIdx != null ) {
				IGiKbGelSpreadByEachIdxKey keyEachIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByEachIdxKey();
				keyEachIdx.setRequiredExpandEach( keepObj.getRequiredExpandEach() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapEachIdx = indexByEachIdx.get( keyEachIdx );
				if( mapEachIdx != null ) {
					mapEachIdx.remove( keepObj.getPKey() );
					if( mapEachIdx.size() <= 0 ) {
						indexByEachIdx.remove( keyEachIdx );
					}
				}
			}

			if( indexByLastIdx != null ) {
				IGiKbGelSpreadByLastIdxKey keyLastIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByLastIdxKey();
				keyLastIdx.setOptionalExpandLast( keepObj.getOptionalExpandLast() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapLastIdx = indexByLastIdx.get( keyLastIdx );
				if( mapLastIdx != null ) {
					mapLastIdx.remove( keepObj.getPKey() );
					if( mapLastIdx.size() <= 0 ) {
						indexByLastIdx.remove( keyLastIdx );
					}
				}
			}

			if( indexByLoneIdx != null ) {
				IGiKbGelSpreadByLoneIdxKey keyLoneIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByLoneIdxKey();
				keyLoneIdx.setOptionalExpandLone( keepObj.getOptionalExpandLone() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapLoneIdx = indexByLoneIdx.get( keyLoneIdx );
				if( mapLoneIdx != null ) {
					mapLoneIdx.remove( keepObj.getPKey() );
					if( mapLoneIdx.size() <= 0 ) {
						indexByLoneIdx.remove( keyLoneIdx );
					}
				}
			}

			if( indexByEmptyIdx != null ) {
				IGiKbGelSpreadByEmptyIdxKey keyEmptyIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByEmptyIdxKey();
				keyEmptyIdx.setOptionalExpandEmpty( keepObj.getOptionalExpandEmpty() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapEmptyIdx = indexByEmptyIdx.get( keyEmptyIdx );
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
			keepObj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().realiseGelInstruction( Obj );

			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByBetweenIdx != null ) {
				IGiKbGelSpreadByBetweenIdxKey keyBetweenIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByBetweenIdxKey();
				keyBetweenIdx.setOptionalExpandBetween( keepObj.getOptionalExpandBetween() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapBetweenIdx = indexByBetweenIdx.get( keyBetweenIdx );
				if( mapBetweenIdx != null ) {
					mapBetweenIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByBeforeIdx != null ) {
				IGiKbGelSpreadByBeforeIdxKey keyBeforeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByBeforeIdxKey();
				keyBeforeIdx.setOptionalExpandBefore( keepObj.getOptionalExpandBefore() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapBeforeIdx = indexByBeforeIdx.get( keyBeforeIdx );
				if( mapBeforeIdx != null ) {
					mapBeforeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByFirstIdx != null ) {
				IGiKbGelSpreadByFirstIdxKey keyFirstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByFirstIdxKey();
				keyFirstIdx.setOptionalExpandFirst( keepObj.getOptionalExpandFirst() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapFirstIdx = indexByFirstIdx.get( keyFirstIdx );
				if( mapFirstIdx != null ) {
					mapFirstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByEachIdx != null ) {
				IGiKbGelSpreadByEachIdxKey keyEachIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByEachIdxKey();
				keyEachIdx.setRequiredExpandEach( keepObj.getRequiredExpandEach() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapEachIdx = indexByEachIdx.get( keyEachIdx );
				if( mapEachIdx != null ) {
					mapEachIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByLastIdx != null ) {
				IGiKbGelSpreadByLastIdxKey keyLastIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByLastIdxKey();
				keyLastIdx.setOptionalExpandLast( keepObj.getOptionalExpandLast() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapLastIdx = indexByLastIdx.get( keyLastIdx );
				if( mapLastIdx != null ) {
					mapLastIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByLoneIdx != null ) {
				IGiKbGelSpreadByLoneIdxKey keyLoneIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByLoneIdxKey();
				keyLoneIdx.setOptionalExpandLone( keepObj.getOptionalExpandLone() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapLoneIdx = indexByLoneIdx.get( keyLoneIdx );
				if( mapLoneIdx != null ) {
					mapLoneIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByEmptyIdx != null ) {
				IGiKbGelSpreadByEmptyIdxKey keyEmptyIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByEmptyIdxKey();
				keyEmptyIdx.setOptionalExpandEmpty( keepObj.getOptionalExpandEmpty() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapEmptyIdx = indexByEmptyIdx.get( keyEmptyIdx );
				if( mapEmptyIdx != null ) {
					mapEmptyIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGelSpread != null ) {
				allGelSpread.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().realiseGelInstruction( keepObj );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGelSpread != null ) {
				allGelSpread.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByBetweenIdx != null ) {
				IGiKbGelSpreadByBetweenIdxKey keyBetweenIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByBetweenIdxKey();
				keyBetweenIdx.setOptionalExpandBetween( keepObj.getOptionalExpandBetween() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapBetweenIdx = indexByBetweenIdx.get( keyBetweenIdx );
				if( mapBetweenIdx != null ) {
					mapBetweenIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByBeforeIdx != null ) {
				IGiKbGelSpreadByBeforeIdxKey keyBeforeIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByBeforeIdxKey();
				keyBeforeIdx.setOptionalExpandBefore( keepObj.getOptionalExpandBefore() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapBeforeIdx = indexByBeforeIdx.get( keyBeforeIdx );
				if( mapBeforeIdx != null ) {
					mapBeforeIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByFirstIdx != null ) {
				IGiKbGelSpreadByFirstIdxKey keyFirstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByFirstIdxKey();
				keyFirstIdx.setOptionalExpandFirst( keepObj.getOptionalExpandFirst() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapFirstIdx = indexByFirstIdx.get( keyFirstIdx );
				if( mapFirstIdx != null ) {
					mapFirstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByEachIdx != null ) {
				IGiKbGelSpreadByEachIdxKey keyEachIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByEachIdxKey();
				keyEachIdx.setRequiredExpandEach( keepObj.getRequiredExpandEach() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapEachIdx = indexByEachIdx.get( keyEachIdx );
				if( mapEachIdx != null ) {
					mapEachIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByLastIdx != null ) {
				IGiKbGelSpreadByLastIdxKey keyLastIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByLastIdxKey();
				keyLastIdx.setOptionalExpandLast( keepObj.getOptionalExpandLast() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapLastIdx = indexByLastIdx.get( keyLastIdx );
				if( mapLastIdx != null ) {
					mapLastIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByLoneIdx != null ) {
				IGiKbGelSpreadByLoneIdxKey keyLoneIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByLoneIdxKey();
				keyLoneIdx.setOptionalExpandLone( keepObj.getOptionalExpandLone() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapLoneIdx = indexByLoneIdx.get( keyLoneIdx );
				if( mapLoneIdx != null ) {
					mapLoneIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByEmptyIdx != null ) {
				IGiKbGelSpreadByEmptyIdxKey keyEmptyIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByEmptyIdxKey();
				keyEmptyIdx.setOptionalExpandEmpty( keepObj.getOptionalExpandEmpty() );
				Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj > mapEmptyIdx = indexByEmptyIdx.get( keyEmptyIdx );
				if( mapEmptyIdx != null ) {
					mapEmptyIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGelSpreadObj createGelSpread( IGiKbGelSpreadObj Obj ) {
		IGiKbGelSpreadObj obj = Obj;
		IGiKbGelSpread rec = obj.getGelSpreadRec();
		schema.getGiKbBackingStore().getTableGelSpread().createGelSpread(
			null,
			rec );
		obj.copyRecToPKey();
		if( obj.getClassCode() == runtimeClassCode ) {
			obj = (IGiKbGelSpreadObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGelSpreadObj readGelSpread( IGiKbGelInstructionPKey pkey ) {
		return( readGelSpread( pkey, false ) );
	}

	@Override
	public IGiKbGelSpreadObj readGelSpread( IGiKbGelInstructionPKey pkey, boolean forceRead ) {
		IGiKbGelSpreadObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGelSpread readRec = schema.getGiKbBackingStore().getTableGelSpread().readDerivedByPIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredGelCacheId(),
						pkey.getRequiredGelInstId() );
			if( readRec != null ) {
				obj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGelSpreadObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGelSpreadObj readGelSpread( long TenantId,
		long GelCacheId,
		long GelInstId ) {
		return( readGelSpread( TenantId,
			GelCacheId,
			GelInstId, false ) );
	}

	@Override
	public IGiKbGelSpreadObj readGelSpread( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead ) {
		IGiKbGelSpreadObj obj = null;
		IGiKbGelSpread readRec = schema.getGiKbBackingStore().getTableGelSpread().readDerivedByPIdx( null,
			TenantId,
			GelCacheId,
			GelInstId );
		if( readRec != null ) {
				obj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGelSpreadObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGelSpreadObj readCachedGelSpread( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelSpreadObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGelSpread( IGiKbGelSpreadObj obj )
	{
		final String S_ProcName = "GiKbGelSpreadTableObj.reallyDeepDisposeGelSpread() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelSpreadObj existing = readCachedGelSpread( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbGelSpreadByBetweenIdxKey keyBetweenIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByBetweenIdxKey();
		keyBetweenIdx.setOptionalExpandBetween( existing.getOptionalExpandBetween() );

		IGiKbGelSpreadByBeforeIdxKey keyBeforeIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByBeforeIdxKey();
		keyBeforeIdx.setOptionalExpandBefore( existing.getOptionalExpandBefore() );

		IGiKbGelSpreadByFirstIdxKey keyFirstIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByFirstIdxKey();
		keyFirstIdx.setOptionalExpandFirst( existing.getOptionalExpandFirst() );

		IGiKbGelSpreadByEachIdxKey keyEachIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByEachIdxKey();
		keyEachIdx.setRequiredExpandEach( existing.getRequiredExpandEach() );

		IGiKbGelSpreadByLastIdxKey keyLastIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByLastIdxKey();
		keyLastIdx.setOptionalExpandLast( existing.getOptionalExpandLast() );

		IGiKbGelSpreadByLoneIdxKey keyLoneIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByLoneIdxKey();
		keyLoneIdx.setOptionalExpandLone( existing.getOptionalExpandLone() );

		IGiKbGelSpreadByEmptyIdxKey keyEmptyIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByEmptyIdxKey();
		keyEmptyIdx.setOptionalExpandEmpty( existing.getOptionalExpandEmpty() );



		if( indexByBetweenIdx != null ) {
			if( indexByBetweenIdx.containsKey( keyBetweenIdx ) ) {
				indexByBetweenIdx.get( keyBetweenIdx ).remove( pkey );
				if( indexByBetweenIdx.get( keyBetweenIdx ).size() <= 0 ) {
					indexByBetweenIdx.remove( keyBetweenIdx );
				}
			}
		}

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
	public void deepDisposeGelSpread( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelSpreadObj obj = readCachedGelSpread( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGelSpreadObj lockGelSpread( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelSpreadObj locked = null;
		IGiKbGelSpread lockRec = schema.getGiKbBackingStore().getTableGelSpread().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().constructByClassCode( lockRec.getClassCode() );
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGelSpreadObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGelSpread", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGelSpreadObj> readAllGelSpread() {
		return( readAllGelSpread( false ) );
	}

	@Override
	public List<IGiKbGelSpreadObj> readAllGelSpread( boolean forceRead ) {
		final String S_ProcName = "readAllGelSpread";
		if( ( allGelSpread == null ) || forceRead ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> map = new HashMap<IGiKbGelInstructionPKey,IGiKbGelSpreadObj>();
			allGelSpread = map;
			IGiKbGelSpread[] recList = schema.getGiKbBackingStore().getTableGelSpread().readAllDerived( null );
			IGiKbGelSpread rec;
			IGiKbGelSpreadObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelSpreadObj realised = (IGiKbGelSpreadObj)obj.realise();
			}
		}
		int len = allGelSpread.size();
		IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
		Iterator<IGiKbGelSpreadObj> valIter = allGelSpread.values().iterator();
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
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
		List<IGiKbGelSpreadObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelSpreadObj> readCachedAllGelSpread() {
		final String S_ProcName = "readCachedAllGelSpread";
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>();
		if( allGelSpread != null ) {
			int len = allGelSpread.size();
			IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
			Iterator<IGiKbGelSpreadObj> valIter = allGelSpread.values().iterator();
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
		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
	public IGiKbGelSpreadObj readGelSpreadByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		return( readGelSpreadByPIdx( TenantId,
			GelCacheId,
			GelInstId,
			false ) );
	}

	@Override
	public IGiKbGelSpreadObj readGelSpreadByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead )
	{
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		IGiKbGelSpreadObj obj = readGelSpread( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByTenantIdx( long TenantId )
	{
		return( readGelSpreadByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelSpreadByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelSpreadObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelSpreadObj realised = (IGiKbGelSpreadObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
		Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
		List<IGiKbGelSpreadObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		return( readGelSpreadByGelCacheIdx( TenantId,
			GelCacheId,
			false ) );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelSpreadByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( ( ! forceRead ) && indexByGelCacheIdx.containsKey( key ) ) {
			dict = indexByGelCacheIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelSpreadObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelSpreadObj realised = (IGiKbGelSpreadObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGelCacheIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
		Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
		List<IGiKbGelSpreadObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		return( readGelSpreadByChainIdx( ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelSpreadByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( ( ! forceRead ) && indexByChainIdx.containsKey( key ) ) {
			dict = indexByChainIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelSpreadObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelSpreadObj realised = (IGiKbGelSpreadObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByChainIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
		Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
		List<IGiKbGelSpreadObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByBetweenIdx( String ExpandBetween )
	{
		return( readGelSpreadByBetweenIdx( ExpandBetween,
			false ) );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByBetweenIdx( String ExpandBetween,
		boolean forceRead )
	{
		final String S_ProcName = "readGelSpreadByBetweenIdx";
		IGiKbGelSpreadByBetweenIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByBetweenIdxKey();
		key.setOptionalExpandBetween( ExpandBetween );
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
		if( indexByBetweenIdx == null ) {
			indexByBetweenIdx = new HashMap< IGiKbGelSpreadByBetweenIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( ( ! forceRead ) && indexByBetweenIdx.containsKey( key ) ) {
			dict = indexByBetweenIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelSpreadObj>();
			IGiKbGelSpreadObj obj;
			IGiKbGelSpread[] recList = schema.getGiKbBackingStore().getTableGelSpread().readDerivedByBetweenIdx( null,
				ExpandBetween );
			IGiKbGelSpread rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelSpreadObj realised = (IGiKbGelSpreadObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByBetweenIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
		Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
		List<IGiKbGelSpreadObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByBeforeIdx( String ExpandBefore )
	{
		return( readGelSpreadByBeforeIdx( ExpandBefore,
			false ) );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByBeforeIdx( String ExpandBefore,
		boolean forceRead )
	{
		final String S_ProcName = "readGelSpreadByBeforeIdx";
		IGiKbGelSpreadByBeforeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByBeforeIdxKey();
		key.setOptionalExpandBefore( ExpandBefore );
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
		if( indexByBeforeIdx == null ) {
			indexByBeforeIdx = new HashMap< IGiKbGelSpreadByBeforeIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( ( ! forceRead ) && indexByBeforeIdx.containsKey( key ) ) {
			dict = indexByBeforeIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelSpreadObj>();
			IGiKbGelSpreadObj obj;
			IGiKbGelSpread[] recList = schema.getGiKbBackingStore().getTableGelSpread().readDerivedByBeforeIdx( null,
				ExpandBefore );
			IGiKbGelSpread rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelSpreadObj realised = (IGiKbGelSpreadObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByBeforeIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
		Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
		List<IGiKbGelSpreadObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByFirstIdx( String ExpandFirst )
	{
		return( readGelSpreadByFirstIdx( ExpandFirst,
			false ) );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByFirstIdx( String ExpandFirst,
		boolean forceRead )
	{
		final String S_ProcName = "readGelSpreadByFirstIdx";
		IGiKbGelSpreadByFirstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByFirstIdxKey();
		key.setOptionalExpandFirst( ExpandFirst );
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
		if( indexByFirstIdx == null ) {
			indexByFirstIdx = new HashMap< IGiKbGelSpreadByFirstIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( ( ! forceRead ) && indexByFirstIdx.containsKey( key ) ) {
			dict = indexByFirstIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelSpreadObj>();
			IGiKbGelSpreadObj obj;
			IGiKbGelSpread[] recList = schema.getGiKbBackingStore().getTableGelSpread().readDerivedByFirstIdx( null,
				ExpandFirst );
			IGiKbGelSpread rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelSpreadObj realised = (IGiKbGelSpreadObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByFirstIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
		Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
		List<IGiKbGelSpreadObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByEachIdx( String ExpandEach )
	{
		return( readGelSpreadByEachIdx( ExpandEach,
			false ) );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByEachIdx( String ExpandEach,
		boolean forceRead )
	{
		final String S_ProcName = "readGelSpreadByEachIdx";
		IGiKbGelSpreadByEachIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByEachIdxKey();
		key.setRequiredExpandEach( ExpandEach );
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
		if( indexByEachIdx == null ) {
			indexByEachIdx = new HashMap< IGiKbGelSpreadByEachIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( ( ! forceRead ) && indexByEachIdx.containsKey( key ) ) {
			dict = indexByEachIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelSpreadObj>();
			IGiKbGelSpreadObj obj;
			IGiKbGelSpread[] recList = schema.getGiKbBackingStore().getTableGelSpread().readDerivedByEachIdx( null,
				ExpandEach );
			IGiKbGelSpread rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelSpreadObj realised = (IGiKbGelSpreadObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByEachIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
		Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
		List<IGiKbGelSpreadObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByLastIdx( String ExpandLast )
	{
		return( readGelSpreadByLastIdx( ExpandLast,
			false ) );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByLastIdx( String ExpandLast,
		boolean forceRead )
	{
		final String S_ProcName = "readGelSpreadByLastIdx";
		IGiKbGelSpreadByLastIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByLastIdxKey();
		key.setOptionalExpandLast( ExpandLast );
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
		if( indexByLastIdx == null ) {
			indexByLastIdx = new HashMap< IGiKbGelSpreadByLastIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( ( ! forceRead ) && indexByLastIdx.containsKey( key ) ) {
			dict = indexByLastIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelSpreadObj>();
			IGiKbGelSpreadObj obj;
			IGiKbGelSpread[] recList = schema.getGiKbBackingStore().getTableGelSpread().readDerivedByLastIdx( null,
				ExpandLast );
			IGiKbGelSpread rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelSpreadObj realised = (IGiKbGelSpreadObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByLastIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
		Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
		List<IGiKbGelSpreadObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByLoneIdx( String ExpandLone )
	{
		return( readGelSpreadByLoneIdx( ExpandLone,
			false ) );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByLoneIdx( String ExpandLone,
		boolean forceRead )
	{
		final String S_ProcName = "readGelSpreadByLoneIdx";
		IGiKbGelSpreadByLoneIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByLoneIdxKey();
		key.setOptionalExpandLone( ExpandLone );
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
		if( indexByLoneIdx == null ) {
			indexByLoneIdx = new HashMap< IGiKbGelSpreadByLoneIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( ( ! forceRead ) && indexByLoneIdx.containsKey( key ) ) {
			dict = indexByLoneIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelSpreadObj>();
			IGiKbGelSpreadObj obj;
			IGiKbGelSpread[] recList = schema.getGiKbBackingStore().getTableGelSpread().readDerivedByLoneIdx( null,
				ExpandLone );
			IGiKbGelSpread rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelSpreadObj realised = (IGiKbGelSpreadObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByLoneIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
		Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
		List<IGiKbGelSpreadObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByEmptyIdx( String ExpandEmpty )
	{
		return( readGelSpreadByEmptyIdx( ExpandEmpty,
			false ) );
	}

	@Override
	public List<IGiKbGelSpreadObj> readGelSpreadByEmptyIdx( String ExpandEmpty,
		boolean forceRead )
	{
		final String S_ProcName = "readGelSpreadByEmptyIdx";
		IGiKbGelSpreadByEmptyIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByEmptyIdxKey();
		key.setOptionalExpandEmpty( ExpandEmpty );
		Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
		if( indexByEmptyIdx == null ) {
			indexByEmptyIdx = new HashMap< IGiKbGelSpreadByEmptyIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( ( ! forceRead ) && indexByEmptyIdx.containsKey( key ) ) {
			dict = indexByEmptyIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelSpreadObj>();
			IGiKbGelSpreadObj obj;
			IGiKbGelSpread[] recList = schema.getGiKbBackingStore().getTableGelSpread().readDerivedByEmptyIdx( null,
				ExpandEmpty );
			IGiKbGelSpread rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelSpreadObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelSpreadObj realised = (IGiKbGelSpreadObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByEmptyIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
		Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
		List<IGiKbGelSpreadObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGelSpreadObj readCachedGelSpreadByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelSpreadObj obj = null;
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		obj = readCachedGelSpread( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGelSpreadObj> readCachedGelSpreadByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGelSpreadByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
				Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
			IGiKbGelSpreadObj obj;
			Iterator<IGiKbGelSpreadObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
	public List<IGiKbGelSpreadObj> readCachedGelSpreadByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "readCachedGelSpreadByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>();
		if( indexByGelCacheIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
			if( indexByGelCacheIdx.containsKey( key ) ) {
				dict = indexByGelCacheIdx.get( key );
				int len = dict.size();
				IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
				Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
			IGiKbGelSpreadObj obj;
			Iterator<IGiKbGelSpreadObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
	public List<IGiKbGelSpreadObj> readCachedGelSpreadByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "readCachedGelSpreadByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>();
		if( indexByChainIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
			if( indexByChainIdx.containsKey( key ) ) {
				dict = indexByChainIdx.get( key );
				int len = dict.size();
				IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
				Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
			IGiKbGelSpreadObj obj;
			Iterator<IGiKbGelSpreadObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
	public List<IGiKbGelSpreadObj> readCachedGelSpreadByBetweenIdx( String ExpandBetween )
	{
		final String S_ProcName = "readCachedGelSpreadByBetweenIdx";
		IGiKbGelSpreadByBetweenIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByBetweenIdxKey();
		key.setOptionalExpandBetween( ExpandBetween );
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>();
		if( indexByBetweenIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
			if( indexByBetweenIdx.containsKey( key ) ) {
				dict = indexByBetweenIdx.get( key );
				int len = dict.size();
				IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
				Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
			IGiKbGelSpreadObj obj;
			Iterator<IGiKbGelSpreadObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
	public List<IGiKbGelSpreadObj> readCachedGelSpreadByBeforeIdx( String ExpandBefore )
	{
		final String S_ProcName = "readCachedGelSpreadByBeforeIdx";
		IGiKbGelSpreadByBeforeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByBeforeIdxKey();
		key.setOptionalExpandBefore( ExpandBefore );
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>();
		if( indexByBeforeIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
			if( indexByBeforeIdx.containsKey( key ) ) {
				dict = indexByBeforeIdx.get( key );
				int len = dict.size();
				IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
				Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
			IGiKbGelSpreadObj obj;
			Iterator<IGiKbGelSpreadObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
	public List<IGiKbGelSpreadObj> readCachedGelSpreadByFirstIdx( String ExpandFirst )
	{
		final String S_ProcName = "readCachedGelSpreadByFirstIdx";
		IGiKbGelSpreadByFirstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByFirstIdxKey();
		key.setOptionalExpandFirst( ExpandFirst );
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>();
		if( indexByFirstIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
			if( indexByFirstIdx.containsKey( key ) ) {
				dict = indexByFirstIdx.get( key );
				int len = dict.size();
				IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
				Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
			IGiKbGelSpreadObj obj;
			Iterator<IGiKbGelSpreadObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
	public List<IGiKbGelSpreadObj> readCachedGelSpreadByEachIdx( String ExpandEach )
	{
		final String S_ProcName = "readCachedGelSpreadByEachIdx";
		IGiKbGelSpreadByEachIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByEachIdxKey();
		key.setRequiredExpandEach( ExpandEach );
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>();
		if( indexByEachIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
			if( indexByEachIdx.containsKey( key ) ) {
				dict = indexByEachIdx.get( key );
				int len = dict.size();
				IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
				Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
			IGiKbGelSpreadObj obj;
			Iterator<IGiKbGelSpreadObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
	public List<IGiKbGelSpreadObj> readCachedGelSpreadByLastIdx( String ExpandLast )
	{
		final String S_ProcName = "readCachedGelSpreadByLastIdx";
		IGiKbGelSpreadByLastIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByLastIdxKey();
		key.setOptionalExpandLast( ExpandLast );
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>();
		if( indexByLastIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
			if( indexByLastIdx.containsKey( key ) ) {
				dict = indexByLastIdx.get( key );
				int len = dict.size();
				IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
				Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
			IGiKbGelSpreadObj obj;
			Iterator<IGiKbGelSpreadObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
	public List<IGiKbGelSpreadObj> readCachedGelSpreadByLoneIdx( String ExpandLone )
	{
		final String S_ProcName = "readCachedGelSpreadByLoneIdx";
		IGiKbGelSpreadByLoneIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByLoneIdxKey();
		key.setOptionalExpandLone( ExpandLone );
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>();
		if( indexByLoneIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
			if( indexByLoneIdx.containsKey( key ) ) {
				dict = indexByLoneIdx.get( key );
				int len = dict.size();
				IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
				Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
			IGiKbGelSpreadObj obj;
			Iterator<IGiKbGelSpreadObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
	public List<IGiKbGelSpreadObj> readCachedGelSpreadByEmptyIdx( String ExpandEmpty )
	{
		final String S_ProcName = "readCachedGelSpreadByEmptyIdx";
		IGiKbGelSpreadByEmptyIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByEmptyIdxKey();
		key.setOptionalExpandEmpty( ExpandEmpty );
		ArrayList<IGiKbGelSpreadObj> arrayList = new ArrayList<IGiKbGelSpreadObj>();
		if( indexByEmptyIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict;
			if( indexByEmptyIdx.containsKey( key ) ) {
				dict = indexByEmptyIdx.get( key );
				int len = dict.size();
				IGiKbGelSpreadObj arr[] = new IGiKbGelSpreadObj[len];
				Iterator<IGiKbGelSpreadObj> valIter = dict.values().iterator();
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
			IGiKbGelSpreadObj obj;
			Iterator<IGiKbGelSpreadObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelSpreadObj> cmp = new Comparator<IGiKbGelSpreadObj>() {
			@Override
			public int compare( IGiKbGelSpreadObj lhs, IGiKbGelSpreadObj rhs ) {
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
	public void deepDisposeGelSpreadByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelSpreadObj obj = readCachedGelSpreadByPIdx( TenantId,
				GelCacheId,
				GelInstId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGelSpreadByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGelSpreadByTenantIdx";
		IGiKbGelSpreadObj obj;
		List<IGiKbGelSpreadObj> arrayList = readCachedGelSpreadByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGelSpreadObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelSpreadByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "deepDisposeGelSpreadByGelCacheIdx";
		IGiKbGelSpreadObj obj;
		List<IGiKbGelSpreadObj> arrayList = readCachedGelSpreadByGelCacheIdx( TenantId,
				GelCacheId );
		if( arrayList != null )  {
			Iterator<IGiKbGelSpreadObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelSpreadByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "deepDisposeGelSpreadByChainIdx";
		IGiKbGelSpreadObj obj;
		List<IGiKbGelSpreadObj> arrayList = readCachedGelSpreadByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelSpreadObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelSpreadByBetweenIdx( String ExpandBetween )
	{
		final String S_ProcName = "deepDisposeGelSpreadByBetweenIdx";
		IGiKbGelSpreadObj obj;
		List<IGiKbGelSpreadObj> arrayList = readCachedGelSpreadByBetweenIdx( ExpandBetween );
		if( arrayList != null )  {
			Iterator<IGiKbGelSpreadObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelSpreadByBeforeIdx( String ExpandBefore )
	{
		final String S_ProcName = "deepDisposeGelSpreadByBeforeIdx";
		IGiKbGelSpreadObj obj;
		List<IGiKbGelSpreadObj> arrayList = readCachedGelSpreadByBeforeIdx( ExpandBefore );
		if( arrayList != null )  {
			Iterator<IGiKbGelSpreadObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelSpreadByFirstIdx( String ExpandFirst )
	{
		final String S_ProcName = "deepDisposeGelSpreadByFirstIdx";
		IGiKbGelSpreadObj obj;
		List<IGiKbGelSpreadObj> arrayList = readCachedGelSpreadByFirstIdx( ExpandFirst );
		if( arrayList != null )  {
			Iterator<IGiKbGelSpreadObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelSpreadByEachIdx( String ExpandEach )
	{
		final String S_ProcName = "deepDisposeGelSpreadByEachIdx";
		IGiKbGelSpreadObj obj;
		List<IGiKbGelSpreadObj> arrayList = readCachedGelSpreadByEachIdx( ExpandEach );
		if( arrayList != null )  {
			Iterator<IGiKbGelSpreadObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelSpreadByLastIdx( String ExpandLast )
	{
		final String S_ProcName = "deepDisposeGelSpreadByLastIdx";
		IGiKbGelSpreadObj obj;
		List<IGiKbGelSpreadObj> arrayList = readCachedGelSpreadByLastIdx( ExpandLast );
		if( arrayList != null )  {
			Iterator<IGiKbGelSpreadObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelSpreadByLoneIdx( String ExpandLone )
	{
		final String S_ProcName = "deepDisposeGelSpreadByLoneIdx";
		IGiKbGelSpreadObj obj;
		List<IGiKbGelSpreadObj> arrayList = readCachedGelSpreadByLoneIdx( ExpandLone );
		if( arrayList != null )  {
			Iterator<IGiKbGelSpreadObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelSpreadByEmptyIdx( String ExpandEmpty )
	{
		final String S_ProcName = "deepDisposeGelSpreadByEmptyIdx";
		IGiKbGelSpreadObj obj;
		List<IGiKbGelSpreadObj> arrayList = readCachedGelSpreadByEmptyIdx( ExpandEmpty );
		if( arrayList != null )  {
			Iterator<IGiKbGelSpreadObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbGelSpreadObj updateGelSpread( IGiKbGelSpreadObj Obj ) {
		IGiKbGelSpreadObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelSpread().updateGelSpread( null,
			Obj.getGelSpreadRec() );
		if( Obj.getClassCode() == ((IGiKbSchemaObj)getSchema()).getGelSpreadTableObj().getClassCode() ) {
			obj = (IGiKbGelSpreadObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGelSpread( IGiKbGelSpreadObj Obj ) {
		IGiKbGelSpreadObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpread( null,
			obj.getGelSpreadRec() );
		Obj.forget();
	}

	@Override
	public void deleteGelSpreadByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelSpreadObj obj = readGelSpread(TenantId,
				GelCacheId,
				GelInstId);
		if( obj != null ) {
			IGiKbGelSpreadEditObj editObj = (IGiKbGelSpreadEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGelSpreadEditObj)obj.beginEdit();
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
		deepDisposeGelSpreadByPIdx( TenantId,
				GelCacheId,
				GelInstId );
	}

	@Override
	public void deleteGelSpreadByTenantIdx( long TenantId )
	{
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGelSpreadObj> iter = dict.values().iterator();
			IGiKbGelSpreadObj obj;
			List<IGiKbGelSpreadObj> toForget = new LinkedList<IGiKbGelSpreadObj>();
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
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByTenantIdx( null,
				TenantId );
		}
		deepDisposeGelSpreadByTenantIdx( TenantId );
	}

	@Override
	public void deleteGelSpreadByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( indexByGelCacheIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict = indexByGelCacheIdx.get( key );
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			Iterator<IGiKbGelSpreadObj> iter = dict.values().iterator();
			IGiKbGelSpreadObj obj;
			List<IGiKbGelSpreadObj> toForget = new LinkedList<IGiKbGelSpreadObj>();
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
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByGelCacheIdx( null,
				TenantId,
				GelCacheId );
		}
		deepDisposeGelSpreadByGelCacheIdx( TenantId,
				GelCacheId );
	}

	@Override
	public void deleteGelSpreadByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( indexByChainIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict = indexByChainIdx.get( key );
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			Iterator<IGiKbGelSpreadObj> iter = dict.values().iterator();
			IGiKbGelSpreadObj obj;
			List<IGiKbGelSpreadObj> toForget = new LinkedList<IGiKbGelSpreadObj>();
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
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		}
		deepDisposeGelSpreadByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
	}

	@Override
	public void deleteGelSpreadByBetweenIdx( String ExpandBetween )
	{
		IGiKbGelSpreadByBetweenIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByBetweenIdxKey();
		key.setOptionalExpandBetween( ExpandBetween );
		if( indexByBetweenIdx == null ) {
			indexByBetweenIdx = new HashMap< IGiKbGelSpreadByBetweenIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( indexByBetweenIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict = indexByBetweenIdx.get( key );
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByBetweenIdx( null,
				ExpandBetween );
			Iterator<IGiKbGelSpreadObj> iter = dict.values().iterator();
			IGiKbGelSpreadObj obj;
			List<IGiKbGelSpreadObj> toForget = new LinkedList<IGiKbGelSpreadObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByBetweenIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByBetweenIdx( null,
				ExpandBetween );
		}
		deepDisposeGelSpreadByBetweenIdx( ExpandBetween );
	}

	@Override
	public void deleteGelSpreadByBeforeIdx( String ExpandBefore )
	{
		IGiKbGelSpreadByBeforeIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByBeforeIdxKey();
		key.setOptionalExpandBefore( ExpandBefore );
		if( indexByBeforeIdx == null ) {
			indexByBeforeIdx = new HashMap< IGiKbGelSpreadByBeforeIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( indexByBeforeIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict = indexByBeforeIdx.get( key );
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByBeforeIdx( null,
				ExpandBefore );
			Iterator<IGiKbGelSpreadObj> iter = dict.values().iterator();
			IGiKbGelSpreadObj obj;
			List<IGiKbGelSpreadObj> toForget = new LinkedList<IGiKbGelSpreadObj>();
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
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByBeforeIdx( null,
				ExpandBefore );
		}
		deepDisposeGelSpreadByBeforeIdx( ExpandBefore );
	}

	@Override
	public void deleteGelSpreadByFirstIdx( String ExpandFirst )
	{
		IGiKbGelSpreadByFirstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByFirstIdxKey();
		key.setOptionalExpandFirst( ExpandFirst );
		if( indexByFirstIdx == null ) {
			indexByFirstIdx = new HashMap< IGiKbGelSpreadByFirstIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( indexByFirstIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict = indexByFirstIdx.get( key );
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByFirstIdx( null,
				ExpandFirst );
			Iterator<IGiKbGelSpreadObj> iter = dict.values().iterator();
			IGiKbGelSpreadObj obj;
			List<IGiKbGelSpreadObj> toForget = new LinkedList<IGiKbGelSpreadObj>();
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
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByFirstIdx( null,
				ExpandFirst );
		}
		deepDisposeGelSpreadByFirstIdx( ExpandFirst );
	}

	@Override
	public void deleteGelSpreadByEachIdx( String ExpandEach )
	{
		IGiKbGelSpreadByEachIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByEachIdxKey();
		key.setRequiredExpandEach( ExpandEach );
		if( indexByEachIdx == null ) {
			indexByEachIdx = new HashMap< IGiKbGelSpreadByEachIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( indexByEachIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict = indexByEachIdx.get( key );
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByEachIdx( null,
				ExpandEach );
			Iterator<IGiKbGelSpreadObj> iter = dict.values().iterator();
			IGiKbGelSpreadObj obj;
			List<IGiKbGelSpreadObj> toForget = new LinkedList<IGiKbGelSpreadObj>();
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
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByEachIdx( null,
				ExpandEach );
		}
		deepDisposeGelSpreadByEachIdx( ExpandEach );
	}

	@Override
	public void deleteGelSpreadByLastIdx( String ExpandLast )
	{
		IGiKbGelSpreadByLastIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByLastIdxKey();
		key.setOptionalExpandLast( ExpandLast );
		if( indexByLastIdx == null ) {
			indexByLastIdx = new HashMap< IGiKbGelSpreadByLastIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( indexByLastIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict = indexByLastIdx.get( key );
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByLastIdx( null,
				ExpandLast );
			Iterator<IGiKbGelSpreadObj> iter = dict.values().iterator();
			IGiKbGelSpreadObj obj;
			List<IGiKbGelSpreadObj> toForget = new LinkedList<IGiKbGelSpreadObj>();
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
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByLastIdx( null,
				ExpandLast );
		}
		deepDisposeGelSpreadByLastIdx( ExpandLast );
	}

	@Override
	public void deleteGelSpreadByLoneIdx( String ExpandLone )
	{
		IGiKbGelSpreadByLoneIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByLoneIdxKey();
		key.setOptionalExpandLone( ExpandLone );
		if( indexByLoneIdx == null ) {
			indexByLoneIdx = new HashMap< IGiKbGelSpreadByLoneIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( indexByLoneIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict = indexByLoneIdx.get( key );
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByLoneIdx( null,
				ExpandLone );
			Iterator<IGiKbGelSpreadObj> iter = dict.values().iterator();
			IGiKbGelSpreadObj obj;
			List<IGiKbGelSpreadObj> toForget = new LinkedList<IGiKbGelSpreadObj>();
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
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByLoneIdx( null,
				ExpandLone );
		}
		deepDisposeGelSpreadByLoneIdx( ExpandLone );
	}

	@Override
	public void deleteGelSpreadByEmptyIdx( String ExpandEmpty )
	{
		IGiKbGelSpreadByEmptyIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSpread().newByEmptyIdxKey();
		key.setOptionalExpandEmpty( ExpandEmpty );
		if( indexByEmptyIdx == null ) {
			indexByEmptyIdx = new HashMap< IGiKbGelSpreadByEmptyIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelSpreadObj > >();
		}
		if( indexByEmptyIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelSpreadObj> dict = indexByEmptyIdx.get( key );
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByEmptyIdx( null,
				ExpandEmpty );
			Iterator<IGiKbGelSpreadObj> iter = dict.values().iterator();
			IGiKbGelSpreadObj obj;
			List<IGiKbGelSpreadObj> toForget = new LinkedList<IGiKbGelSpreadObj>();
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
			schema.getGiKbBackingStore().getTableGelSpread().deleteGelSpreadByEmptyIdx( null,
				ExpandEmpty );
		}
		deepDisposeGelSpreadByEmptyIdx( ExpandEmpty );
	}
}
