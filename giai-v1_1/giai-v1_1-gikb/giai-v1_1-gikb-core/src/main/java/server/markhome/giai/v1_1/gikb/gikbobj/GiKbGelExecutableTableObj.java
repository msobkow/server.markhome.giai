// Description: Java 25 Table Object implementation for GelExecutable.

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

public class GiKbGelExecutableTableObj
	implements IGiKbGelExecutableTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGelExecutable.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGelExecutable.CLASS_CODE;
	private Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> members;
	private Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> allGelExecutable;
	private Map< IGiKbGelInstructionByTenantIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > > indexByTenantIdx;
	private Map< IGiKbGelInstructionByGelCacheIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > > indexByGelCacheIdx;
	private Map< IGiKbGelInstructionByChainIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > > indexByChainIdx;
	private Map< IGiKbGelSequenceByFirstInstIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > > indexByFirstInstIdx;
	private Map< IGiKbGelSequenceByLastInstIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > > indexByLastInstIdx;
	private Map< IGiKbGelExecutableByGenItemIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > > indexByGenItemIdx;
	public static String TABLE_NAME = "GelExecutable";
	public static String TABLE_DBNAME = "gelexec";

	public GiKbGelExecutableTableObj() {
		schema = null;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelExecutableObj>();
		allGelExecutable = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByFirstInstIdx = null;
		indexByLastInstIdx = null;
		indexByGenItemIdx = null;
	}

	public GiKbGelExecutableTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelExecutableObj>();
		allGelExecutable = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByFirstInstIdx = null;
		indexByLastInstIdx = null;
		indexByGenItemIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbGelExecutableTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbGelExecutableTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allGelExecutable = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByFirstInstIdx = null;
		indexByLastInstIdx = null;
		indexByGenItemIdx = null;
		List<IGiKbGelExecutableObj> toForget = new LinkedList<IGiKbGelExecutableObj>();
		IGiKbGelExecutableObj cur = null;
		Iterator<IGiKbGelExecutableObj> iter = members.values().iterator();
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
	 *	GiKbGelExecutableObj.
	 */
	@Override
	public IGiKbGelExecutableObj newInstance() {
		IGiKbGelExecutableObj inst = new GiKbGelExecutableObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGelExecutableObj.
	 */
	@Override
	public IGiKbGelExecutableEditObj newEditInstance( IGiKbGelExecutableObj orig ) {
		IGiKbGelExecutableEditObj edit = new GiKbGelExecutableEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGelExecutableObj realiseGelExecutable( IGiKbGelExecutableObj Obj ) {
		IGiKbGelExecutableObj obj = Obj;
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelExecutableObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGelExecutableObj existingObj = members.get( pkey );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					indexByChainIdx.remove( keyChainIdx );
				}
			}

			if( indexByFirstInstIdx != null ) {
				IGiKbGelSequenceByFirstInstIdxKey keyFirstInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSequence().newByFirstInstIdxKey();
				keyFirstInstIdx.setOptionalFirstInstTenantId( keepObj.getOptionalFirstInstTenantId() );
				keyFirstInstIdx.setOptionalFirstInstGelCacheId( keepObj.getOptionalFirstInstGelCacheId() );
				keyFirstInstIdx.setOptionalFirstInstId( keepObj.getOptionalFirstInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapFirstInstIdx = indexByFirstInstIdx.get( keyFirstInstIdx );
				if( mapFirstInstIdx != null ) {
					indexByFirstInstIdx.remove( keyFirstInstIdx );
				}
			}

			if( indexByLastInstIdx != null ) {
				IGiKbGelSequenceByLastInstIdxKey keyLastInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSequence().newByLastInstIdxKey();
				keyLastInstIdx.setOptionalLastInstTenantId( keepObj.getOptionalLastInstTenantId() );
				keyLastInstIdx.setOptionalLastInstGelCacheId( keepObj.getOptionalLastInstGelCacheId() );
				keyLastInstIdx.setOptionalLastInstId( keepObj.getOptionalLastInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapLastInstIdx = indexByLastInstIdx.get( keyLastInstIdx );
				if( mapLastInstIdx != null ) {
					indexByLastInstIdx.remove( keyLastInstIdx );
				}
			}

			if( indexByGenItemIdx != null ) {
				IGiKbGelExecutableByGenItemIdxKey keyGenItemIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelExecutable().newByGenItemIdxKey();
				keyGenItemIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGenItemIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapGenItemIdx = indexByGenItemIdx.get( keyGenItemIdx );
				if( mapGenItemIdx != null ) {
					mapGenItemIdx.remove( keepObj.getPKey() );
					if( mapGenItemIdx.size() <= 0 ) {
						indexByGenItemIdx.remove( keyGenItemIdx );
					}
				}
			}
			// Keep passing the new object because it's the one with the record
			// that the base table needs to copy to the existing object from
			// the cache.
			keepObj = (IGiKbGelExecutableObj)schema.getGelSequenceTableObj().realiseGelSequence( Obj );

			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByFirstInstIdx != null ) {
				IGiKbGelSequenceByFirstInstIdxKey keyFirstInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSequence().newByFirstInstIdxKey();
				keyFirstInstIdx.setOptionalFirstInstTenantId( keepObj.getOptionalFirstInstTenantId() );
				keyFirstInstIdx.setOptionalFirstInstGelCacheId( keepObj.getOptionalFirstInstGelCacheId() );
				keyFirstInstIdx.setOptionalFirstInstId( keepObj.getOptionalFirstInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapFirstInstIdx = indexByFirstInstIdx.get( keyFirstInstIdx );
				if( mapFirstInstIdx != null ) {
					mapFirstInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByLastInstIdx != null ) {
				IGiKbGelSequenceByLastInstIdxKey keyLastInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSequence().newByLastInstIdxKey();
				keyLastInstIdx.setOptionalLastInstTenantId( keepObj.getOptionalLastInstTenantId() );
				keyLastInstIdx.setOptionalLastInstGelCacheId( keepObj.getOptionalLastInstGelCacheId() );
				keyLastInstIdx.setOptionalLastInstId( keepObj.getOptionalLastInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapLastInstIdx = indexByLastInstIdx.get( keyLastInstIdx );
				if( mapLastInstIdx != null ) {
					mapLastInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGenItemIdx != null ) {
				IGiKbGelExecutableByGenItemIdxKey keyGenItemIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelExecutable().newByGenItemIdxKey();
				keyGenItemIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGenItemIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapGenItemIdx = indexByGenItemIdx.get( keyGenItemIdx );
				if( mapGenItemIdx != null ) {
					mapGenItemIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGelExecutable != null ) {
				allGelExecutable.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj = (IGiKbGelExecutableObj)schema.getGelSequenceTableObj().realiseGelSequence( keepObj );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGelExecutable != null ) {
				allGelExecutable.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByFirstInstIdx != null ) {
				IGiKbGelSequenceByFirstInstIdxKey keyFirstInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSequence().newByFirstInstIdxKey();
				keyFirstInstIdx.setOptionalFirstInstTenantId( keepObj.getOptionalFirstInstTenantId() );
				keyFirstInstIdx.setOptionalFirstInstGelCacheId( keepObj.getOptionalFirstInstGelCacheId() );
				keyFirstInstIdx.setOptionalFirstInstId( keepObj.getOptionalFirstInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapFirstInstIdx = indexByFirstInstIdx.get( keyFirstInstIdx );
				if( mapFirstInstIdx != null ) {
					mapFirstInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByLastInstIdx != null ) {
				IGiKbGelSequenceByLastInstIdxKey keyLastInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSequence().newByLastInstIdxKey();
				keyLastInstIdx.setOptionalLastInstTenantId( keepObj.getOptionalLastInstTenantId() );
				keyLastInstIdx.setOptionalLastInstGelCacheId( keepObj.getOptionalLastInstGelCacheId() );
				keyLastInstIdx.setOptionalLastInstId( keepObj.getOptionalLastInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapLastInstIdx = indexByLastInstIdx.get( keyLastInstIdx );
				if( mapLastInstIdx != null ) {
					mapLastInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGenItemIdx != null ) {
				IGiKbGelExecutableByGenItemIdxKey keyGenItemIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelExecutable().newByGenItemIdxKey();
				keyGenItemIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGenItemIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj > mapGenItemIdx = indexByGenItemIdx.get( keyGenItemIdx );
				if( mapGenItemIdx != null ) {
					mapGenItemIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGelExecutableObj createGelExecutable( IGiKbGelExecutableObj Obj ) {
		IGiKbGelExecutableObj obj = Obj;
		IGiKbGelExecutable rec = obj.getGelExecutableRec();
		schema.getGiKbBackingStore().getTableGelExecutable().createGelExecutable(
			null,
			rec );
		obj.copyRecToPKey();
		if( obj.getClassCode() == runtimeClassCode ) {
			obj = (IGiKbGelExecutableObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGelExecutableObj readGelExecutable( IGiKbGelInstructionPKey pkey ) {
		return( readGelExecutable( pkey, false ) );
	}

	@Override
	public IGiKbGelExecutableObj readGelExecutable( IGiKbGelInstructionPKey pkey, boolean forceRead ) {
		IGiKbGelExecutableObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGelExecutable readRec = schema.getGiKbBackingStore().getTableGelExecutable().readDerivedByPIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredGelCacheId(),
						pkey.getRequiredGelInstId() );
			if( readRec != null ) {
				obj = (IGiKbGelExecutableObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGelExecutableObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGelExecutableObj readGelExecutable( long TenantId,
		long GelCacheId,
		long GelInstId ) {
		return( readGelExecutable( TenantId,
			GelCacheId,
			GelInstId, false ) );
	}

	@Override
	public IGiKbGelExecutableObj readGelExecutable( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead ) {
		IGiKbGelExecutableObj obj = null;
		IGiKbGelExecutable readRec = schema.getGiKbBackingStore().getTableGelExecutable().readDerivedByPIdx( null,
			TenantId,
			GelCacheId,
			GelInstId );
		if( readRec != null ) {
				obj = (IGiKbGelExecutableObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGelExecutableObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGelExecutableObj readCachedGelExecutable( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelExecutableObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGelExecutable( IGiKbGelExecutableObj obj )
	{
		final String S_ProcName = "GiKbGelExecutableTableObj.reallyDeepDisposeGelExecutable() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelExecutableObj existing = readCachedGelExecutable( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbGelExecutableByGenItemIdxKey keyGenItemIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelExecutable().newByGenItemIdxKey();
		keyGenItemIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyGenItemIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );


		schema.getGelCallTableObj().deepDisposeGelCallBySeqIdx( existing.getRequiredTenantId(),
						existing.getRequiredGelCacheId(),
						existing.getRequiredGelInstId() );

		if( indexByGenItemIdx != null ) {
			if( indexByGenItemIdx.containsKey( keyGenItemIdx ) ) {
				indexByGenItemIdx.get( keyGenItemIdx ).remove( pkey );
				if( indexByGenItemIdx.get( keyGenItemIdx ).size() <= 0 ) {
					indexByGenItemIdx.remove( keyGenItemIdx );
				}
			}
		}


		schema.getGelSequenceTableObj().reallyDeepDisposeGelSequence( obj );
	}
	@Override
	public void deepDisposeGelExecutable( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelExecutableObj obj = readCachedGelExecutable( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGelExecutableObj lockGelExecutable( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelExecutableObj locked = null;
		IGiKbGelExecutable lockRec = schema.getGiKbBackingStore().getTableGelExecutable().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = (IGiKbGelExecutableObj)schema.getGelInstructionTableObj().constructByClassCode( lockRec.getClassCode() );
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGelExecutableObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGelExecutable", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGelExecutableObj> readAllGelExecutable() {
		return( readAllGelExecutable( false ) );
	}

	@Override
	public List<IGiKbGelExecutableObj> readAllGelExecutable( boolean forceRead ) {
		final String S_ProcName = "readAllGelExecutable";
		if( ( allGelExecutable == null ) || forceRead ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> map = new HashMap<IGiKbGelInstructionPKey,IGiKbGelExecutableObj>();
			allGelExecutable = map;
			IGiKbGelExecutable[] recList = schema.getGiKbBackingStore().getTableGelExecutable().readAllDerived( null );
			IGiKbGelExecutable rec;
			IGiKbGelExecutableObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelExecutableObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelExecutableObj realised = (IGiKbGelExecutableObj)obj.realise();
			}
		}
		int len = allGelExecutable.size();
		IGiKbGelExecutableObj arr[] = new IGiKbGelExecutableObj[len];
		Iterator<IGiKbGelExecutableObj> valIter = allGelExecutable.values().iterator();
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
		ArrayList<IGiKbGelExecutableObj> arrayList = new ArrayList<IGiKbGelExecutableObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelExecutableObj> cmp = new Comparator<IGiKbGelExecutableObj>() {
			@Override
			public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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
		List<IGiKbGelExecutableObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelExecutableObj> readCachedAllGelExecutable() {
		final String S_ProcName = "readCachedAllGelExecutable";
		ArrayList<IGiKbGelExecutableObj> arrayList = new ArrayList<IGiKbGelExecutableObj>();
		if( allGelExecutable != null ) {
			int len = allGelExecutable.size();
			IGiKbGelExecutableObj arr[] = new IGiKbGelExecutableObj[len];
			Iterator<IGiKbGelExecutableObj> valIter = allGelExecutable.values().iterator();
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
		Comparator<IGiKbGelExecutableObj> cmp = new Comparator<IGiKbGelExecutableObj>() {
			public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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
	public IGiKbGelExecutableObj readGelExecutableByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		return( readGelExecutableByPIdx( TenantId,
			GelCacheId,
			GelInstId,
			false ) );
	}

	@Override
	public IGiKbGelExecutableObj readGelExecutableByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead )
	{
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		IGiKbGelExecutableObj obj = readGelExecutable( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGelExecutableObj> readGelExecutableByTenantIdx( long TenantId )
	{
		return( readGelExecutableByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGelExecutableObj> readGelExecutableByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelExecutableByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExecutableObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelExecutableObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelExecutableObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelExecutableObj realised = (IGiKbGelExecutableObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelExecutableObj arr[] = new IGiKbGelExecutableObj[len];
		Iterator<IGiKbGelExecutableObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelExecutableObj> arrayList = new ArrayList<IGiKbGelExecutableObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelExecutableObj> cmp = new Comparator<IGiKbGelExecutableObj>() {
			@Override
			public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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
		List<IGiKbGelExecutableObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelExecutableObj> readGelExecutableByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		return( readGelExecutableByGelCacheIdx( TenantId,
			GelCacheId,
			false ) );
	}

	@Override
	public List<IGiKbGelExecutableObj> readGelExecutableByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelExecutableByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict;
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExecutableObj > >();
		}
		if( ( ! forceRead ) && indexByGelCacheIdx.containsKey( key ) ) {
			dict = indexByGelCacheIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelExecutableObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelExecutableObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelExecutableObj realised = (IGiKbGelExecutableObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGelCacheIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelExecutableObj arr[] = new IGiKbGelExecutableObj[len];
		Iterator<IGiKbGelExecutableObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelExecutableObj> arrayList = new ArrayList<IGiKbGelExecutableObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelExecutableObj> cmp = new Comparator<IGiKbGelExecutableObj>() {
			@Override
			public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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
		List<IGiKbGelExecutableObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelExecutableObj> readGelExecutableByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		return( readGelExecutableByChainIdx( ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelExecutableObj> readGelExecutableByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelExecutableByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict;
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExecutableObj > >();
		}
		if( ( ! forceRead ) && indexByChainIdx.containsKey( key ) ) {
			dict = indexByChainIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelExecutableObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelExecutableObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelExecutableObj realised = (IGiKbGelExecutableObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByChainIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelExecutableObj arr[] = new IGiKbGelExecutableObj[len];
		Iterator<IGiKbGelExecutableObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelExecutableObj> arrayList = new ArrayList<IGiKbGelExecutableObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelExecutableObj> cmp = new Comparator<IGiKbGelExecutableObj>() {
			@Override
			public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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
		List<IGiKbGelExecutableObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelExecutableObj> readGelExecutableByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId )
	{
		return( readGelExecutableByFirstInstIdx( FirstInstTenantId,
			FirstInstGelCacheId,
			FirstInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelExecutableObj> readGelExecutableByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelExecutableByFirstInstIdx";
		IGiKbGelSequenceByFirstInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSequence().newByFirstInstIdxKey();
		key.setOptionalFirstInstTenantId( FirstInstTenantId );
		key.setOptionalFirstInstGelCacheId( FirstInstGelCacheId );
		key.setOptionalFirstInstId( FirstInstId );
		Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict;
		if( indexByFirstInstIdx == null ) {
			indexByFirstInstIdx = new HashMap< IGiKbGelSequenceByFirstInstIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExecutableObj > >();
		}
		if( ( ! forceRead ) && indexByFirstInstIdx.containsKey( key ) ) {
			dict = indexByFirstInstIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelExecutableObj>();
			IGiKbGelSequenceObj obj;
			IGiKbGelSequence[] recList = schema.getGiKbBackingStore().getTableGelSequence().readDerivedByFirstInstIdx( null,
				FirstInstTenantId,
				FirstInstGelCacheId,
				FirstInstId );
			IGiKbGelSequence rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelExecutableObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelExecutableObj realised = (IGiKbGelExecutableObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByFirstInstIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelExecutableObj arr[] = new IGiKbGelExecutableObj[len];
		Iterator<IGiKbGelExecutableObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelExecutableObj> arrayList = new ArrayList<IGiKbGelExecutableObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelExecutableObj> cmp = new Comparator<IGiKbGelExecutableObj>() {
			@Override
			public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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
		List<IGiKbGelExecutableObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelExecutableObj> readGelExecutableByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId )
	{
		return( readGelExecutableByLastInstIdx( LastInstTenantId,
			LastInstGelCacheId,
			LastInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelExecutableObj> readGelExecutableByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelExecutableByLastInstIdx";
		IGiKbGelSequenceByLastInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSequence().newByLastInstIdxKey();
		key.setOptionalLastInstTenantId( LastInstTenantId );
		key.setOptionalLastInstGelCacheId( LastInstGelCacheId );
		key.setOptionalLastInstId( LastInstId );
		Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict;
		if( indexByLastInstIdx == null ) {
			indexByLastInstIdx = new HashMap< IGiKbGelSequenceByLastInstIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExecutableObj > >();
		}
		if( ( ! forceRead ) && indexByLastInstIdx.containsKey( key ) ) {
			dict = indexByLastInstIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelExecutableObj>();
			IGiKbGelSequenceObj obj;
			IGiKbGelSequence[] recList = schema.getGiKbBackingStore().getTableGelSequence().readDerivedByLastInstIdx( null,
				LastInstTenantId,
				LastInstGelCacheId,
				LastInstId );
			IGiKbGelSequence rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelExecutableObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelExecutableObj realised = (IGiKbGelExecutableObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByLastInstIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelExecutableObj arr[] = new IGiKbGelExecutableObj[len];
		Iterator<IGiKbGelExecutableObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelExecutableObj> arrayList = new ArrayList<IGiKbGelExecutableObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelExecutableObj> cmp = new Comparator<IGiKbGelExecutableObj>() {
			@Override
			public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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
		List<IGiKbGelExecutableObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelExecutableObj> readGelExecutableByGenItemIdx( long TenantId,
		long GelCacheId )
	{
		return( readGelExecutableByGenItemIdx( TenantId,
			GelCacheId,
			false ) );
	}

	@Override
	public List<IGiKbGelExecutableObj> readGelExecutableByGenItemIdx( long TenantId,
		long GelCacheId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelExecutableByGenItemIdx";
		IGiKbGelExecutableByGenItemIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelExecutable().newByGenItemIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict;
		if( indexByGenItemIdx == null ) {
			indexByGenItemIdx = new HashMap< IGiKbGelExecutableByGenItemIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExecutableObj > >();
		}
		if( ( ! forceRead ) && indexByGenItemIdx.containsKey( key ) ) {
			dict = indexByGenItemIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelExecutableObj>();
			IGiKbGelExecutableObj obj;
			IGiKbGelExecutable[] recList = schema.getGiKbBackingStore().getTableGelExecutable().readDerivedByGenItemIdx( null,
				TenantId,
				GelCacheId );
			IGiKbGelExecutable rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelExecutableObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelExecutableObj realised = (IGiKbGelExecutableObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGenItemIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelExecutableObj arr[] = new IGiKbGelExecutableObj[len];
		Iterator<IGiKbGelExecutableObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelExecutableObj> arrayList = new ArrayList<IGiKbGelExecutableObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelExecutableObj> cmp = new Comparator<IGiKbGelExecutableObj>() {
			@Override
			public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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
		List<IGiKbGelExecutableObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGelExecutableObj readCachedGelExecutableByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelExecutableObj obj = null;
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		obj = readCachedGelExecutable( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGelExecutableObj> readCachedGelExecutableByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGelExecutableByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGelExecutableObj> arrayList = new ArrayList<IGiKbGelExecutableObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGelExecutableObj arr[] = new IGiKbGelExecutableObj[len];
				Iterator<IGiKbGelExecutableObj> valIter = dict.values().iterator();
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
			IGiKbGelExecutableObj obj;
			Iterator<IGiKbGelExecutableObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelExecutableObj> cmp = new Comparator<IGiKbGelExecutableObj>() {
			@Override
			public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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
	public List<IGiKbGelExecutableObj> readCachedGelExecutableByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "readCachedGelExecutableByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		ArrayList<IGiKbGelExecutableObj> arrayList = new ArrayList<IGiKbGelExecutableObj>();
		if( indexByGelCacheIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict;
			if( indexByGelCacheIdx.containsKey( key ) ) {
				dict = indexByGelCacheIdx.get( key );
				int len = dict.size();
				IGiKbGelExecutableObj arr[] = new IGiKbGelExecutableObj[len];
				Iterator<IGiKbGelExecutableObj> valIter = dict.values().iterator();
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
			IGiKbGelExecutableObj obj;
			Iterator<IGiKbGelExecutableObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelExecutableObj> cmp = new Comparator<IGiKbGelExecutableObj>() {
			@Override
			public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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
	public List<IGiKbGelExecutableObj> readCachedGelExecutableByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "readCachedGelExecutableByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		ArrayList<IGiKbGelExecutableObj> arrayList = new ArrayList<IGiKbGelExecutableObj>();
		if( indexByChainIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict;
			if( indexByChainIdx.containsKey( key ) ) {
				dict = indexByChainIdx.get( key );
				int len = dict.size();
				IGiKbGelExecutableObj arr[] = new IGiKbGelExecutableObj[len];
				Iterator<IGiKbGelExecutableObj> valIter = dict.values().iterator();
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
			IGiKbGelExecutableObj obj;
			Iterator<IGiKbGelExecutableObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelExecutableObj> cmp = new Comparator<IGiKbGelExecutableObj>() {
			@Override
			public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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
	public List<IGiKbGelExecutableObj> readCachedGelExecutableByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId )
	{
		final String S_ProcName = "readCachedGelExecutableByFirstInstIdx";
		IGiKbGelSequenceByFirstInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSequence().newByFirstInstIdxKey();
		key.setOptionalFirstInstTenantId( FirstInstTenantId );
		key.setOptionalFirstInstGelCacheId( FirstInstGelCacheId );
		key.setOptionalFirstInstId( FirstInstId );
		ArrayList<IGiKbGelExecutableObj> arrayList = new ArrayList<IGiKbGelExecutableObj>();
		if( indexByFirstInstIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict;
			if( indexByFirstInstIdx.containsKey( key ) ) {
				dict = indexByFirstInstIdx.get( key );
				int len = dict.size();
				IGiKbGelExecutableObj arr[] = new IGiKbGelExecutableObj[len];
				Iterator<IGiKbGelExecutableObj> valIter = dict.values().iterator();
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
			IGiKbGelExecutableObj obj;
			Iterator<IGiKbGelExecutableObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelExecutableObj> cmp = new Comparator<IGiKbGelExecutableObj>() {
			@Override
			public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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
	public List<IGiKbGelExecutableObj> readCachedGelExecutableByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId )
	{
		final String S_ProcName = "readCachedGelExecutableByLastInstIdx";
		IGiKbGelSequenceByLastInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSequence().newByLastInstIdxKey();
		key.setOptionalLastInstTenantId( LastInstTenantId );
		key.setOptionalLastInstGelCacheId( LastInstGelCacheId );
		key.setOptionalLastInstId( LastInstId );
		ArrayList<IGiKbGelExecutableObj> arrayList = new ArrayList<IGiKbGelExecutableObj>();
		if( indexByLastInstIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict;
			if( indexByLastInstIdx.containsKey( key ) ) {
				dict = indexByLastInstIdx.get( key );
				int len = dict.size();
				IGiKbGelExecutableObj arr[] = new IGiKbGelExecutableObj[len];
				Iterator<IGiKbGelExecutableObj> valIter = dict.values().iterator();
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
			IGiKbGelExecutableObj obj;
			Iterator<IGiKbGelExecutableObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelExecutableObj> cmp = new Comparator<IGiKbGelExecutableObj>() {
			@Override
			public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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
	public List<IGiKbGelExecutableObj> readCachedGelExecutableByGenItemIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "readCachedGelExecutableByGenItemIdx";
		IGiKbGelExecutableByGenItemIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelExecutable().newByGenItemIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		ArrayList<IGiKbGelExecutableObj> arrayList = new ArrayList<IGiKbGelExecutableObj>();
		if( indexByGenItemIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict;
			if( indexByGenItemIdx.containsKey( key ) ) {
				dict = indexByGenItemIdx.get( key );
				int len = dict.size();
				IGiKbGelExecutableObj arr[] = new IGiKbGelExecutableObj[len];
				Iterator<IGiKbGelExecutableObj> valIter = dict.values().iterator();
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
			IGiKbGelExecutableObj obj;
			Iterator<IGiKbGelExecutableObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelExecutableObj> cmp = new Comparator<IGiKbGelExecutableObj>() {
			@Override
			public int compare( IGiKbGelExecutableObj lhs, IGiKbGelExecutableObj rhs ) {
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
	public void deepDisposeGelExecutableByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelExecutableObj obj = readCachedGelExecutableByPIdx( TenantId,
				GelCacheId,
				GelInstId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGelExecutableByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGelExecutableByTenantIdx";
		IGiKbGelExecutableObj obj;
		List<IGiKbGelExecutableObj> arrayList = readCachedGelExecutableByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGelExecutableObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelExecutableByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "deepDisposeGelExecutableByGelCacheIdx";
		IGiKbGelExecutableObj obj;
		List<IGiKbGelExecutableObj> arrayList = readCachedGelExecutableByGelCacheIdx( TenantId,
				GelCacheId );
		if( arrayList != null )  {
			Iterator<IGiKbGelExecutableObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelExecutableByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "deepDisposeGelExecutableByChainIdx";
		IGiKbGelExecutableObj obj;
		List<IGiKbGelExecutableObj> arrayList = readCachedGelExecutableByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelExecutableObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelExecutableByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId )
	{
		final String S_ProcName = "deepDisposeGelExecutableByFirstInstIdx";
		IGiKbGelExecutableObj obj;
		List<IGiKbGelExecutableObj> arrayList = readCachedGelExecutableByFirstInstIdx( FirstInstTenantId,
				FirstInstGelCacheId,
				FirstInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelExecutableObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelExecutableByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId )
	{
		final String S_ProcName = "deepDisposeGelExecutableByLastInstIdx";
		IGiKbGelExecutableObj obj;
		List<IGiKbGelExecutableObj> arrayList = readCachedGelExecutableByLastInstIdx( LastInstTenantId,
				LastInstGelCacheId,
				LastInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelExecutableObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelExecutableByGenItemIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "deepDisposeGelExecutableByGenItemIdx";
		IGiKbGelExecutableObj obj;
		List<IGiKbGelExecutableObj> arrayList = readCachedGelExecutableByGenItemIdx( TenantId,
				GelCacheId );
		if( arrayList != null )  {
			Iterator<IGiKbGelExecutableObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbGelExecutableObj updateGelExecutable( IGiKbGelExecutableObj Obj ) {
		IGiKbGelExecutableObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelExecutable().updateGelExecutable( null,
			Obj.getGelExecutableRec() );
		if( Obj.getClassCode() == ((IGiKbSchemaObj)getSchema()).getGelExecutableTableObj().getClassCode() ) {
			obj = (IGiKbGelExecutableObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGelExecutable( IGiKbGelExecutableObj Obj ) {
		IGiKbGelExecutableObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelExecutable().deleteGelExecutable( null,
			obj.getGelExecutableRec() );
		Obj.forget();
	}

	@Override
	public void deleteGelExecutableByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelExecutableObj obj = readGelExecutable(TenantId,
				GelCacheId,
				GelInstId);
		if( obj != null ) {
			IGiKbGelExecutableEditObj editObj = (IGiKbGelExecutableEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGelExecutableEditObj)obj.beginEdit();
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
		deepDisposeGelExecutableByPIdx( TenantId,
				GelCacheId,
				GelInstId );
	}

	@Override
	public void deleteGelExecutableByTenantIdx( long TenantId )
	{
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExecutableObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGelExecutable().deleteGelExecutableByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGelExecutableObj> iter = dict.values().iterator();
			IGiKbGelExecutableObj obj;
			List<IGiKbGelExecutableObj> toForget = new LinkedList<IGiKbGelExecutableObj>();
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
			schema.getGiKbBackingStore().getTableGelExecutable().deleteGelExecutableByTenantIdx( null,
				TenantId );
		}
		deepDisposeGelExecutableByTenantIdx( TenantId );
	}

	@Override
	public void deleteGelExecutableByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExecutableObj > >();
		}
		if( indexByGelCacheIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict = indexByGelCacheIdx.get( key );
			schema.getGiKbBackingStore().getTableGelExecutable().deleteGelExecutableByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			Iterator<IGiKbGelExecutableObj> iter = dict.values().iterator();
			IGiKbGelExecutableObj obj;
			List<IGiKbGelExecutableObj> toForget = new LinkedList<IGiKbGelExecutableObj>();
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
			schema.getGiKbBackingStore().getTableGelExecutable().deleteGelExecutableByGelCacheIdx( null,
				TenantId,
				GelCacheId );
		}
		deepDisposeGelExecutableByGelCacheIdx( TenantId,
				GelCacheId );
	}

	@Override
	public void deleteGelExecutableByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExecutableObj > >();
		}
		if( indexByChainIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict = indexByChainIdx.get( key );
			schema.getGiKbBackingStore().getTableGelExecutable().deleteGelExecutableByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			Iterator<IGiKbGelExecutableObj> iter = dict.values().iterator();
			IGiKbGelExecutableObj obj;
			List<IGiKbGelExecutableObj> toForget = new LinkedList<IGiKbGelExecutableObj>();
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
			schema.getGiKbBackingStore().getTableGelExecutable().deleteGelExecutableByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		}
		deepDisposeGelExecutableByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
	}

	@Override
	public void deleteGelExecutableByFirstInstIdx( Long FirstInstTenantId,
		Long FirstInstGelCacheId,
		Long FirstInstId )
	{
		IGiKbGelSequenceByFirstInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSequence().newByFirstInstIdxKey();
		key.setOptionalFirstInstTenantId( FirstInstTenantId );
		key.setOptionalFirstInstGelCacheId( FirstInstGelCacheId );
		key.setOptionalFirstInstId( FirstInstId );
		if( indexByFirstInstIdx == null ) {
			indexByFirstInstIdx = new HashMap< IGiKbGelSequenceByFirstInstIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExecutableObj > >();
		}
		if( indexByFirstInstIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict = indexByFirstInstIdx.get( key );
			schema.getGiKbBackingStore().getTableGelExecutable().deleteGelExecutableByFirstInstIdx( null,
				FirstInstTenantId,
				FirstInstGelCacheId,
				FirstInstId );
			Iterator<IGiKbGelExecutableObj> iter = dict.values().iterator();
			IGiKbGelExecutableObj obj;
			List<IGiKbGelExecutableObj> toForget = new LinkedList<IGiKbGelExecutableObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByFirstInstIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelExecutable().deleteGelExecutableByFirstInstIdx( null,
				FirstInstTenantId,
				FirstInstGelCacheId,
				FirstInstId );
		}
		deepDisposeGelExecutableByFirstInstIdx( FirstInstTenantId,
				FirstInstGelCacheId,
				FirstInstId );
	}

	@Override
	public void deleteGelExecutableByLastInstIdx( Long LastInstTenantId,
		Long LastInstGelCacheId,
		Long LastInstId )
	{
		IGiKbGelSequenceByLastInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelSequence().newByLastInstIdxKey();
		key.setOptionalLastInstTenantId( LastInstTenantId );
		key.setOptionalLastInstGelCacheId( LastInstGelCacheId );
		key.setOptionalLastInstId( LastInstId );
		if( indexByLastInstIdx == null ) {
			indexByLastInstIdx = new HashMap< IGiKbGelSequenceByLastInstIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExecutableObj > >();
		}
		if( indexByLastInstIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict = indexByLastInstIdx.get( key );
			schema.getGiKbBackingStore().getTableGelExecutable().deleteGelExecutableByLastInstIdx( null,
				LastInstTenantId,
				LastInstGelCacheId,
				LastInstId );
			Iterator<IGiKbGelExecutableObj> iter = dict.values().iterator();
			IGiKbGelExecutableObj obj;
			List<IGiKbGelExecutableObj> toForget = new LinkedList<IGiKbGelExecutableObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByLastInstIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelExecutable().deleteGelExecutableByLastInstIdx( null,
				LastInstTenantId,
				LastInstGelCacheId,
				LastInstId );
		}
		deepDisposeGelExecutableByLastInstIdx( LastInstTenantId,
				LastInstGelCacheId,
				LastInstId );
	}

	@Override
	public void deleteGelExecutableByGenItemIdx( long TenantId,
		long GelCacheId )
	{
		IGiKbGelExecutableByGenItemIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelExecutable().newByGenItemIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		if( indexByGenItemIdx == null ) {
			indexByGenItemIdx = new HashMap< IGiKbGelExecutableByGenItemIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelExecutableObj > >();
		}
		if( indexByGenItemIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelExecutableObj> dict = indexByGenItemIdx.get( key );
			schema.getGiKbBackingStore().getTableGelExecutable().deleteGelExecutableByGenItemIdx( null,
				TenantId,
				GelCacheId );
			Iterator<IGiKbGelExecutableObj> iter = dict.values().iterator();
			IGiKbGelExecutableObj obj;
			List<IGiKbGelExecutableObj> toForget = new LinkedList<IGiKbGelExecutableObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByGenItemIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelExecutable().deleteGelExecutableByGenItemIdx( null,
				TenantId,
				GelCacheId );
		}
		deepDisposeGelExecutableByGenItemIdx( TenantId,
				GelCacheId );
	}
}
