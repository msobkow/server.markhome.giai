// Description: Java 25 Table Object implementation for GelCall.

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

public class GiKbGelCallTableObj
	implements IGiKbGelCallTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGelCall.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGelCall.CLASS_CODE;
	private Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> members;
	private Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> allGelCall;
	private Map< IGiKbGelInstructionByTenantIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > > indexByTenantIdx;
	private Map< IGiKbGelInstructionByGelCacheIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > > indexByGelCacheIdx;
	private Map< IGiKbGelInstructionByChainIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > > indexByChainIdx;
	private Map< IGiKbGelCallByCacheIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > > indexByCacheIdx;
	private Map< IGiKbGelCallBySeqIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > > indexBySeqIdx;
	private Map< IGiKbGelCallByCallInstIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > > indexByCallInstIdx;
	private Map< IGiKbGelCallByPrevInstIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > > indexByPrevInstIdx;
	private Map< IGiKbGelCallByNextInstIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > > indexByNextInstIdx;
	public static String TABLE_NAME = "GelCall";
	public static String TABLE_DBNAME = "gelcall";

	public GiKbGelCallTableObj() {
		schema = null;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelCallObj>();
		allGelCall = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByCacheIdx = null;
		indexBySeqIdx = null;
		indexByCallInstIdx = null;
		indexByPrevInstIdx = null;
		indexByNextInstIdx = null;
	}

	public GiKbGelCallTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelCallObj>();
		allGelCall = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByCacheIdx = null;
		indexBySeqIdx = null;
		indexByCallInstIdx = null;
		indexByPrevInstIdx = null;
		indexByNextInstIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbGelCallTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbGelCallTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allGelCall = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		indexByCacheIdx = null;
		indexBySeqIdx = null;
		indexByCallInstIdx = null;
		indexByPrevInstIdx = null;
		indexByNextInstIdx = null;
		List<IGiKbGelCallObj> toForget = new LinkedList<IGiKbGelCallObj>();
		IGiKbGelCallObj cur = null;
		Iterator<IGiKbGelCallObj> iter = members.values().iterator();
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
	 *	GiKbGelCallObj.
	 */
	@Override
	public IGiKbGelCallObj newInstance() {
		IGiKbGelCallObj inst = new GiKbGelCallObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGelCallObj.
	 */
	@Override
	public IGiKbGelCallEditObj newEditInstance( IGiKbGelCallObj orig ) {
		IGiKbGelCallEditObj edit = new GiKbGelCallEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGelCallObj realiseGelCall( IGiKbGelCallObj Obj ) {
		IGiKbGelCallObj obj = Obj;
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelCallObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGelCallObj existingObj = members.get( pkey );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					indexByChainIdx.remove( keyChainIdx );
				}
			}

			if( indexByCacheIdx != null ) {
				IGiKbGelCallByCacheIdxKey keyCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByCacheIdxKey();
				keyCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapCacheIdx = indexByCacheIdx.get( keyCacheIdx );
				if( mapCacheIdx != null ) {
					mapCacheIdx.remove( keepObj.getPKey() );
					if( mapCacheIdx.size() <= 0 ) {
						indexByCacheIdx.remove( keyCacheIdx );
					}
				}
			}

			if( indexBySeqIdx != null ) {
				IGiKbGelCallBySeqIdxKey keySeqIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newBySeqIdxKey();
				keySeqIdx.setOptionalSeqInstTenantId( keepObj.getOptionalSeqInstTenantId() );
				keySeqIdx.setOptionalSeqInstGelCacheId( keepObj.getOptionalSeqInstGelCacheId() );
				keySeqIdx.setOptionalSeqInstId( keepObj.getOptionalSeqInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapSeqIdx = indexBySeqIdx.get( keySeqIdx );
				if( mapSeqIdx != null ) {
					mapSeqIdx.remove( keepObj.getPKey() );
					if( mapSeqIdx.size() <= 0 ) {
						indexBySeqIdx.remove( keySeqIdx );
					}
				}
			}

			if( indexByCallInstIdx != null ) {
				IGiKbGelCallByCallInstIdxKey keyCallInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByCallInstIdxKey();
				keyCallInstIdx.setOptionalCallInstTenantId( keepObj.getOptionalCallInstTenantId() );
				keyCallInstIdx.setOptionalCallInstGelCacheId( keepObj.getOptionalCallInstGelCacheId() );
				keyCallInstIdx.setOptionalCallInstId( keepObj.getOptionalCallInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapCallInstIdx = indexByCallInstIdx.get( keyCallInstIdx );
				if( mapCallInstIdx != null ) {
					mapCallInstIdx.remove( keepObj.getPKey() );
					if( mapCallInstIdx.size() <= 0 ) {
						indexByCallInstIdx.remove( keyCallInstIdx );
					}
				}
			}

			if( indexByPrevInstIdx != null ) {
				IGiKbGelCallByPrevInstIdxKey keyPrevInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByPrevInstIdxKey();
				keyPrevInstIdx.setOptionalPrevInstTenantId( keepObj.getOptionalPrevInstTenantId() );
				keyPrevInstIdx.setOptionalPrevInstGelCacheId( keepObj.getOptionalPrevInstGelCacheId() );
				keyPrevInstIdx.setOptionalPrevInstGelInstId( keepObj.getOptionalPrevInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapPrevInstIdx = indexByPrevInstIdx.get( keyPrevInstIdx );
				if( mapPrevInstIdx != null ) {
					mapPrevInstIdx.remove( keepObj.getPKey() );
					if( mapPrevInstIdx.size() <= 0 ) {
						indexByPrevInstIdx.remove( keyPrevInstIdx );
					}
				}
			}

			if( indexByNextInstIdx != null ) {
				IGiKbGelCallByNextInstIdxKey keyNextInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByNextInstIdxKey();
				keyNextInstIdx.setOptionalNextInstTenantId( keepObj.getOptionalNextInstTenantId() );
				keyNextInstIdx.setOptionalNextInstGelCacheId( keepObj.getOptionalNextInstGelCacheId() );
				keyNextInstIdx.setOptionalNextInstGelInstId( keepObj.getOptionalNextInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapNextInstIdx = indexByNextInstIdx.get( keyNextInstIdx );
				if( mapNextInstIdx != null ) {
					mapNextInstIdx.remove( keepObj.getPKey() );
					if( mapNextInstIdx.size() <= 0 ) {
						indexByNextInstIdx.remove( keyNextInstIdx );
					}
				}
			}
			// Keep passing the new object because it's the one with the record
			// that the base table needs to copy to the existing object from
			// the cache.
			keepObj = (IGiKbGelCallObj)schema.getGelInstructionTableObj().realiseGelInstruction( Obj );

			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCacheIdx != null ) {
				IGiKbGelCallByCacheIdxKey keyCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByCacheIdxKey();
				keyCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapCacheIdx = indexByCacheIdx.get( keyCacheIdx );
				if( mapCacheIdx != null ) {
					mapCacheIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexBySeqIdx != null ) {
				IGiKbGelCallBySeqIdxKey keySeqIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newBySeqIdxKey();
				keySeqIdx.setOptionalSeqInstTenantId( keepObj.getOptionalSeqInstTenantId() );
				keySeqIdx.setOptionalSeqInstGelCacheId( keepObj.getOptionalSeqInstGelCacheId() );
				keySeqIdx.setOptionalSeqInstId( keepObj.getOptionalSeqInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapSeqIdx = indexBySeqIdx.get( keySeqIdx );
				if( mapSeqIdx != null ) {
					mapSeqIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCallInstIdx != null ) {
				IGiKbGelCallByCallInstIdxKey keyCallInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByCallInstIdxKey();
				keyCallInstIdx.setOptionalCallInstTenantId( keepObj.getOptionalCallInstTenantId() );
				keyCallInstIdx.setOptionalCallInstGelCacheId( keepObj.getOptionalCallInstGelCacheId() );
				keyCallInstIdx.setOptionalCallInstId( keepObj.getOptionalCallInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapCallInstIdx = indexByCallInstIdx.get( keyCallInstIdx );
				if( mapCallInstIdx != null ) {
					mapCallInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByPrevInstIdx != null ) {
				IGiKbGelCallByPrevInstIdxKey keyPrevInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByPrevInstIdxKey();
				keyPrevInstIdx.setOptionalPrevInstTenantId( keepObj.getOptionalPrevInstTenantId() );
				keyPrevInstIdx.setOptionalPrevInstGelCacheId( keepObj.getOptionalPrevInstGelCacheId() );
				keyPrevInstIdx.setOptionalPrevInstGelInstId( keepObj.getOptionalPrevInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapPrevInstIdx = indexByPrevInstIdx.get( keyPrevInstIdx );
				if( mapPrevInstIdx != null ) {
					mapPrevInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNextInstIdx != null ) {
				IGiKbGelCallByNextInstIdxKey keyNextInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByNextInstIdxKey();
				keyNextInstIdx.setOptionalNextInstTenantId( keepObj.getOptionalNextInstTenantId() );
				keyNextInstIdx.setOptionalNextInstGelCacheId( keepObj.getOptionalNextInstGelCacheId() );
				keyNextInstIdx.setOptionalNextInstGelInstId( keepObj.getOptionalNextInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapNextInstIdx = indexByNextInstIdx.get( keyNextInstIdx );
				if( mapNextInstIdx != null ) {
					mapNextInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGelCall != null ) {
				allGelCall.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj = (IGiKbGelCallObj)schema.getGelInstructionTableObj().realiseGelInstruction( keepObj );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGelCall != null ) {
				allGelCall.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCacheIdx != null ) {
				IGiKbGelCallByCacheIdxKey keyCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByCacheIdxKey();
				keyCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapCacheIdx = indexByCacheIdx.get( keyCacheIdx );
				if( mapCacheIdx != null ) {
					mapCacheIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexBySeqIdx != null ) {
				IGiKbGelCallBySeqIdxKey keySeqIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newBySeqIdxKey();
				keySeqIdx.setOptionalSeqInstTenantId( keepObj.getOptionalSeqInstTenantId() );
				keySeqIdx.setOptionalSeqInstGelCacheId( keepObj.getOptionalSeqInstGelCacheId() );
				keySeqIdx.setOptionalSeqInstId( keepObj.getOptionalSeqInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapSeqIdx = indexBySeqIdx.get( keySeqIdx );
				if( mapSeqIdx != null ) {
					mapSeqIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByCallInstIdx != null ) {
				IGiKbGelCallByCallInstIdxKey keyCallInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByCallInstIdxKey();
				keyCallInstIdx.setOptionalCallInstTenantId( keepObj.getOptionalCallInstTenantId() );
				keyCallInstIdx.setOptionalCallInstGelCacheId( keepObj.getOptionalCallInstGelCacheId() );
				keyCallInstIdx.setOptionalCallInstId( keepObj.getOptionalCallInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapCallInstIdx = indexByCallInstIdx.get( keyCallInstIdx );
				if( mapCallInstIdx != null ) {
					mapCallInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByPrevInstIdx != null ) {
				IGiKbGelCallByPrevInstIdxKey keyPrevInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByPrevInstIdxKey();
				keyPrevInstIdx.setOptionalPrevInstTenantId( keepObj.getOptionalPrevInstTenantId() );
				keyPrevInstIdx.setOptionalPrevInstGelCacheId( keepObj.getOptionalPrevInstGelCacheId() );
				keyPrevInstIdx.setOptionalPrevInstGelInstId( keepObj.getOptionalPrevInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapPrevInstIdx = indexByPrevInstIdx.get( keyPrevInstIdx );
				if( mapPrevInstIdx != null ) {
					mapPrevInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNextInstIdx != null ) {
				IGiKbGelCallByNextInstIdxKey keyNextInstIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByNextInstIdxKey();
				keyNextInstIdx.setOptionalNextInstTenantId( keepObj.getOptionalNextInstTenantId() );
				keyNextInstIdx.setOptionalNextInstGelCacheId( keepObj.getOptionalNextInstGelCacheId() );
				keyNextInstIdx.setOptionalNextInstGelInstId( keepObj.getOptionalNextInstGelInstId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelCallObj > mapNextInstIdx = indexByNextInstIdx.get( keyNextInstIdx );
				if( mapNextInstIdx != null ) {
					mapNextInstIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGelCallObj createGelCall( IGiKbGelCallObj Obj ) {
		IGiKbGelCallObj obj = Obj;
		IGiKbGelCall rec = obj.getGelCallRec();
		schema.getGiKbBackingStore().getTableGelCall().createGelCall(
			null,
			rec );
		obj.copyRecToPKey();
		if( obj.getClassCode() == runtimeClassCode ) {
			obj = (IGiKbGelCallObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGelCallObj readGelCall( IGiKbGelInstructionPKey pkey ) {
		return( readGelCall( pkey, false ) );
	}

	@Override
	public IGiKbGelCallObj readGelCall( IGiKbGelInstructionPKey pkey, boolean forceRead ) {
		IGiKbGelCallObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGelCall readRec = schema.getGiKbBackingStore().getTableGelCall().readDerivedByPIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredGelCacheId(),
						pkey.getRequiredGelInstId() );
			if( readRec != null ) {
				obj = (IGiKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGelCallObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGelCallObj readGelCall( long TenantId,
		long GelCacheId,
		long GelInstId ) {
		return( readGelCall( TenantId,
			GelCacheId,
			GelInstId, false ) );
	}

	@Override
	public IGiKbGelCallObj readGelCall( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead ) {
		IGiKbGelCallObj obj = null;
		IGiKbGelCall readRec = schema.getGiKbBackingStore().getTableGelCall().readDerivedByPIdx( null,
			TenantId,
			GelCacheId,
			GelInstId );
		if( readRec != null ) {
				obj = (IGiKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGelCallObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGelCallObj readCachedGelCall( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelCallObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGelCall( IGiKbGelCallObj obj )
	{
		final String S_ProcName = "GiKbGelCallTableObj.reallyDeepDisposeGelCall() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelCallObj existing = readCachedGelCall( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbGelCallByCacheIdxKey keyCacheIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByCacheIdxKey();
		keyCacheIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyCacheIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );

		IGiKbGelCallBySeqIdxKey keySeqIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newBySeqIdxKey();
		keySeqIdx.setOptionalSeqInstTenantId( existing.getOptionalSeqInstTenantId() );
		keySeqIdx.setOptionalSeqInstGelCacheId( existing.getOptionalSeqInstGelCacheId() );
		keySeqIdx.setOptionalSeqInstId( existing.getOptionalSeqInstId() );

		IGiKbGelCallByCallInstIdxKey keyCallInstIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByCallInstIdxKey();
		keyCallInstIdx.setOptionalCallInstTenantId( existing.getOptionalCallInstTenantId() );
		keyCallInstIdx.setOptionalCallInstGelCacheId( existing.getOptionalCallInstGelCacheId() );
		keyCallInstIdx.setOptionalCallInstId( existing.getOptionalCallInstId() );

		IGiKbGelCallByPrevInstIdxKey keyPrevInstIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByPrevInstIdxKey();
		keyPrevInstIdx.setOptionalPrevInstTenantId( existing.getOptionalPrevInstTenantId() );
		keyPrevInstIdx.setOptionalPrevInstGelCacheId( existing.getOptionalPrevInstGelCacheId() );
		keyPrevInstIdx.setOptionalPrevInstGelInstId( existing.getOptionalPrevInstGelInstId() );

		IGiKbGelCallByNextInstIdxKey keyNextInstIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByNextInstIdxKey();
		keyNextInstIdx.setOptionalNextInstTenantId( existing.getOptionalNextInstTenantId() );
		keyNextInstIdx.setOptionalNextInstGelCacheId( existing.getOptionalNextInstGelCacheId() );
		keyNextInstIdx.setOptionalNextInstGelInstId( existing.getOptionalNextInstGelInstId() );



		if( indexByCacheIdx != null ) {
			if( indexByCacheIdx.containsKey( keyCacheIdx ) ) {
				indexByCacheIdx.get( keyCacheIdx ).remove( pkey );
				if( indexByCacheIdx.get( keyCacheIdx ).size() <= 0 ) {
					indexByCacheIdx.remove( keyCacheIdx );
				}
			}
		}

		if( indexBySeqIdx != null ) {
			if( indexBySeqIdx.containsKey( keySeqIdx ) ) {
				indexBySeqIdx.get( keySeqIdx ).remove( pkey );
				if( indexBySeqIdx.get( keySeqIdx ).size() <= 0 ) {
					indexBySeqIdx.remove( keySeqIdx );
				}
			}
		}

		if( indexByCallInstIdx != null ) {
			if( indexByCallInstIdx.containsKey( keyCallInstIdx ) ) {
				indexByCallInstIdx.get( keyCallInstIdx ).remove( pkey );
				if( indexByCallInstIdx.get( keyCallInstIdx ).size() <= 0 ) {
					indexByCallInstIdx.remove( keyCallInstIdx );
				}
			}
		}

		if( indexByPrevInstIdx != null ) {
			if( indexByPrevInstIdx.containsKey( keyPrevInstIdx ) ) {
				indexByPrevInstIdx.get( keyPrevInstIdx ).remove( pkey );
				if( indexByPrevInstIdx.get( keyPrevInstIdx ).size() <= 0 ) {
					indexByPrevInstIdx.remove( keyPrevInstIdx );
				}
			}
		}

		if( indexByNextInstIdx != null ) {
			if( indexByNextInstIdx.containsKey( keyNextInstIdx ) ) {
				indexByNextInstIdx.get( keyNextInstIdx ).remove( pkey );
				if( indexByNextInstIdx.get( keyNextInstIdx ).size() <= 0 ) {
					indexByNextInstIdx.remove( keyNextInstIdx );
				}
			}
		}


		schema.getGelInstructionTableObj().reallyDeepDisposeGelInstruction( obj );
	}
	@Override
	public void deepDisposeGelCall( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelCallObj obj = readCachedGelCall( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGelCallObj lockGelCall( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelCallObj locked = null;
		IGiKbGelCall lockRec = schema.getGiKbBackingStore().getTableGelCall().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = (IGiKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( lockRec.getClassCode() );
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGelCallObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGelCall", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGelCallObj> readAllGelCall() {
		return( readAllGelCall( false ) );
	}

	@Override
	public List<IGiKbGelCallObj> readAllGelCall( boolean forceRead ) {
		final String S_ProcName = "readAllGelCall";
		if( ( allGelCall == null ) || forceRead ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> map = new HashMap<IGiKbGelInstructionPKey,IGiKbGelCallObj>();
			allGelCall = map;
			IGiKbGelCall[] recList = schema.getGiKbBackingStore().getTableGelCall().readAllDerived( null );
			IGiKbGelCall rec;
			IGiKbGelCallObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelCallObj realised = (IGiKbGelCallObj)obj.realise();
			}
		}
		int len = allGelCall.size();
		IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
		Iterator<IGiKbGelCallObj> valIter = allGelCall.values().iterator();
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
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
		List<IGiKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelCallObj> readCachedAllGelCall() {
		final String S_ProcName = "readCachedAllGelCall";
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>();
		if( allGelCall != null ) {
			int len = allGelCall.size();
			IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
			Iterator<IGiKbGelCallObj> valIter = allGelCall.values().iterator();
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
		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
	public IGiKbGelCallObj readGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		return( readGelCallByPIdx( TenantId,
			GelCacheId,
			GelInstId,
			false ) );
	}

	@Override
	public IGiKbGelCallObj readGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead )
	{
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		IGiKbGelCallObj obj = readGelCall( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallByTenantIdx( long TenantId )
	{
		return( readGelCallByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelCallObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelCallObj realised = (IGiKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
		Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
		List<IGiKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		return( readGelCallByGelCacheIdx( TenantId,
			GelCacheId,
			false ) );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexByGelCacheIdx.containsKey( key ) ) {
			dict = indexByGelCacheIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelCallObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelCallObj realised = (IGiKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGelCacheIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
		Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
		List<IGiKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		return( readGelCallByChainIdx( ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexByChainIdx.containsKey( key ) ) {
			dict = indexByChainIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelCallObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelCallObj realised = (IGiKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByChainIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
		Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
		List<IGiKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallByCacheIdx( long TenantId,
		long GelCacheId )
	{
		return( readGelCallByCacheIdx( TenantId,
			GelCacheId,
			false ) );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallByCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallByCacheIdx";
		IGiKbGelCallByCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
		if( indexByCacheIdx == null ) {
			indexByCacheIdx = new HashMap< IGiKbGelCallByCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexByCacheIdx.containsKey( key ) ) {
			dict = indexByCacheIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelCallObj>();
			IGiKbGelCallObj obj;
			IGiKbGelCall[] recList = schema.getGiKbBackingStore().getTableGelCall().readDerivedByCacheIdx( null,
				TenantId,
				GelCacheId );
			IGiKbGelCall rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelCallObj realised = (IGiKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByCacheIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
		Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
		List<IGiKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId )
	{
		return( readGelCallBySeqIdx( SeqInstTenantId,
			SeqInstGelCacheId,
			SeqInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallBySeqIdx";
		IGiKbGelCallBySeqIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newBySeqIdxKey();
		key.setOptionalSeqInstTenantId( SeqInstTenantId );
		key.setOptionalSeqInstGelCacheId( SeqInstGelCacheId );
		key.setOptionalSeqInstId( SeqInstId );
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
		if( indexBySeqIdx == null ) {
			indexBySeqIdx = new HashMap< IGiKbGelCallBySeqIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexBySeqIdx.containsKey( key ) ) {
			dict = indexBySeqIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelCallObj>();
			IGiKbGelCallObj obj;
			IGiKbGelCall[] recList = schema.getGiKbBackingStore().getTableGelCall().readDerivedBySeqIdx( null,
				SeqInstTenantId,
				SeqInstGelCacheId,
				SeqInstId );
			IGiKbGelCall rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelCallObj realised = (IGiKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexBySeqIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
		Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
		List<IGiKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId )
	{
		return( readGelCallByCallInstIdx( CallInstTenantId,
			CallInstGelCacheId,
			CallInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallByCallInstIdx";
		IGiKbGelCallByCallInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByCallInstIdxKey();
		key.setOptionalCallInstTenantId( CallInstTenantId );
		key.setOptionalCallInstGelCacheId( CallInstGelCacheId );
		key.setOptionalCallInstId( CallInstId );
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
		if( indexByCallInstIdx == null ) {
			indexByCallInstIdx = new HashMap< IGiKbGelCallByCallInstIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexByCallInstIdx.containsKey( key ) ) {
			dict = indexByCallInstIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelCallObj>();
			IGiKbGelCallObj obj;
			IGiKbGelCall[] recList = schema.getGiKbBackingStore().getTableGelCall().readDerivedByCallInstIdx( null,
				CallInstTenantId,
				CallInstGelCacheId,
				CallInstId );
			IGiKbGelCall rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelCallObj realised = (IGiKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByCallInstIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
		Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
		List<IGiKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId )
	{
		return( readGelCallByPrevInstIdx( PrevInstTenantId,
			PrevInstGelCacheId,
			PrevInstGelInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallByPrevInstIdx";
		IGiKbGelCallByPrevInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByPrevInstIdxKey();
		key.setOptionalPrevInstTenantId( PrevInstTenantId );
		key.setOptionalPrevInstGelCacheId( PrevInstGelCacheId );
		key.setOptionalPrevInstGelInstId( PrevInstGelInstId );
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
		if( indexByPrevInstIdx == null ) {
			indexByPrevInstIdx = new HashMap< IGiKbGelCallByPrevInstIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexByPrevInstIdx.containsKey( key ) ) {
			dict = indexByPrevInstIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelCallObj>();
			IGiKbGelCallObj obj;
			IGiKbGelCall[] recList = schema.getGiKbBackingStore().getTableGelCall().readDerivedByPrevInstIdx( null,
				PrevInstTenantId,
				PrevInstGelCacheId,
				PrevInstGelInstId );
			IGiKbGelCall rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelCallObj realised = (IGiKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByPrevInstIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
		Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
		List<IGiKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId )
	{
		return( readGelCallByNextInstIdx( NextInstTenantId,
			NextInstGelCacheId,
			NextInstGelInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelCallObj> readGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCallByNextInstIdx";
		IGiKbGelCallByNextInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByNextInstIdxKey();
		key.setOptionalNextInstTenantId( NextInstTenantId );
		key.setOptionalNextInstGelCacheId( NextInstGelCacheId );
		key.setOptionalNextInstGelInstId( NextInstGelInstId );
		Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
		if( indexByNextInstIdx == null ) {
			indexByNextInstIdx = new HashMap< IGiKbGelCallByNextInstIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( ( ! forceRead ) && indexByNextInstIdx.containsKey( key ) ) {
			dict = indexByNextInstIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelCallObj>();
			IGiKbGelCallObj obj;
			IGiKbGelCall[] recList = schema.getGiKbBackingStore().getTableGelCall().readDerivedByNextInstIdx( null,
				NextInstTenantId,
				NextInstGelCacheId,
				NextInstGelInstId );
			IGiKbGelCall rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelCallObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelCallObj realised = (IGiKbGelCallObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByNextInstIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
		Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
		List<IGiKbGelCallObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGelCallObj readCachedGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelCallObj obj = null;
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		obj = readCachedGelCall( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGelCallObj> readCachedGelCallByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGelCallByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
				Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
			IGiKbGelCallObj obj;
			Iterator<IGiKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
	public List<IGiKbGelCallObj> readCachedGelCallByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "readCachedGelCallByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>();
		if( indexByGelCacheIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
			if( indexByGelCacheIdx.containsKey( key ) ) {
				dict = indexByGelCacheIdx.get( key );
				int len = dict.size();
				IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
				Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
			IGiKbGelCallObj obj;
			Iterator<IGiKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
	public List<IGiKbGelCallObj> readCachedGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "readCachedGelCallByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>();
		if( indexByChainIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
			if( indexByChainIdx.containsKey( key ) ) {
				dict = indexByChainIdx.get( key );
				int len = dict.size();
				IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
				Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
			IGiKbGelCallObj obj;
			Iterator<IGiKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
	public List<IGiKbGelCallObj> readCachedGelCallByCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "readCachedGelCallByCacheIdx";
		IGiKbGelCallByCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>();
		if( indexByCacheIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
			if( indexByCacheIdx.containsKey( key ) ) {
				dict = indexByCacheIdx.get( key );
				int len = dict.size();
				IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
				Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
			IGiKbGelCallObj obj;
			Iterator<IGiKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
	public List<IGiKbGelCallObj> readCachedGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId )
	{
		final String S_ProcName = "readCachedGelCallBySeqIdx";
		IGiKbGelCallBySeqIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newBySeqIdxKey();
		key.setOptionalSeqInstTenantId( SeqInstTenantId );
		key.setOptionalSeqInstGelCacheId( SeqInstGelCacheId );
		key.setOptionalSeqInstId( SeqInstId );
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>();
		if( indexBySeqIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
			if( indexBySeqIdx.containsKey( key ) ) {
				dict = indexBySeqIdx.get( key );
				int len = dict.size();
				IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
				Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
			IGiKbGelCallObj obj;
			Iterator<IGiKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
	public List<IGiKbGelCallObj> readCachedGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId )
	{
		final String S_ProcName = "readCachedGelCallByCallInstIdx";
		IGiKbGelCallByCallInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByCallInstIdxKey();
		key.setOptionalCallInstTenantId( CallInstTenantId );
		key.setOptionalCallInstGelCacheId( CallInstGelCacheId );
		key.setOptionalCallInstId( CallInstId );
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>();
		if( indexByCallInstIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
			if( indexByCallInstIdx.containsKey( key ) ) {
				dict = indexByCallInstIdx.get( key );
				int len = dict.size();
				IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
				Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
			IGiKbGelCallObj obj;
			Iterator<IGiKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
	public List<IGiKbGelCallObj> readCachedGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId )
	{
		final String S_ProcName = "readCachedGelCallByPrevInstIdx";
		IGiKbGelCallByPrevInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByPrevInstIdxKey();
		key.setOptionalPrevInstTenantId( PrevInstTenantId );
		key.setOptionalPrevInstGelCacheId( PrevInstGelCacheId );
		key.setOptionalPrevInstGelInstId( PrevInstGelInstId );
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>();
		if( indexByPrevInstIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
			if( indexByPrevInstIdx.containsKey( key ) ) {
				dict = indexByPrevInstIdx.get( key );
				int len = dict.size();
				IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
				Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
			IGiKbGelCallObj obj;
			Iterator<IGiKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
	public List<IGiKbGelCallObj> readCachedGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId )
	{
		final String S_ProcName = "readCachedGelCallByNextInstIdx";
		IGiKbGelCallByNextInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByNextInstIdxKey();
		key.setOptionalNextInstTenantId( NextInstTenantId );
		key.setOptionalNextInstGelCacheId( NextInstGelCacheId );
		key.setOptionalNextInstGelInstId( NextInstGelInstId );
		ArrayList<IGiKbGelCallObj> arrayList = new ArrayList<IGiKbGelCallObj>();
		if( indexByNextInstIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict;
			if( indexByNextInstIdx.containsKey( key ) ) {
				dict = indexByNextInstIdx.get( key );
				int len = dict.size();
				IGiKbGelCallObj arr[] = new IGiKbGelCallObj[len];
				Iterator<IGiKbGelCallObj> valIter = dict.values().iterator();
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
			IGiKbGelCallObj obj;
			Iterator<IGiKbGelCallObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelCallObj> cmp = new Comparator<IGiKbGelCallObj>() {
			@Override
			public int compare( IGiKbGelCallObj lhs, IGiKbGelCallObj rhs ) {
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
	public void deepDisposeGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelCallObj obj = readCachedGelCallByPIdx( TenantId,
				GelCacheId,
				GelInstId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGelCallByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGelCallByTenantIdx";
		IGiKbGelCallObj obj;
		List<IGiKbGelCallObj> arrayList = readCachedGelCallByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelCallByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "deepDisposeGelCallByGelCacheIdx";
		IGiKbGelCallObj obj;
		List<IGiKbGelCallObj> arrayList = readCachedGelCallByGelCacheIdx( TenantId,
				GelCacheId );
		if( arrayList != null )  {
			Iterator<IGiKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "deepDisposeGelCallByChainIdx";
		IGiKbGelCallObj obj;
		List<IGiKbGelCallObj> arrayList = readCachedGelCallByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelCallByCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "deepDisposeGelCallByCacheIdx";
		IGiKbGelCallObj obj;
		List<IGiKbGelCallObj> arrayList = readCachedGelCallByCacheIdx( TenantId,
				GelCacheId );
		if( arrayList != null )  {
			Iterator<IGiKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId )
	{
		final String S_ProcName = "deepDisposeGelCallBySeqIdx";
		IGiKbGelCallObj obj;
		List<IGiKbGelCallObj> arrayList = readCachedGelCallBySeqIdx( SeqInstTenantId,
				SeqInstGelCacheId,
				SeqInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId )
	{
		final String S_ProcName = "deepDisposeGelCallByCallInstIdx";
		IGiKbGelCallObj obj;
		List<IGiKbGelCallObj> arrayList = readCachedGelCallByCallInstIdx( CallInstTenantId,
				CallInstGelCacheId,
				CallInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId )
	{
		final String S_ProcName = "deepDisposeGelCallByPrevInstIdx";
		IGiKbGelCallObj obj;
		List<IGiKbGelCallObj> arrayList = readCachedGelCallByPrevInstIdx( PrevInstTenantId,
				PrevInstGelCacheId,
				PrevInstGelInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId )
	{
		final String S_ProcName = "deepDisposeGelCallByNextInstIdx";
		IGiKbGelCallObj obj;
		List<IGiKbGelCallObj> arrayList = readCachedGelCallByNextInstIdx( NextInstTenantId,
				NextInstGelCacheId,
				NextInstGelInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelCallObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbGelCallObj updateGelCall( IGiKbGelCallObj Obj ) {
		IGiKbGelCallObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelCall().updateGelCall( null,
			Obj.getGelCallRec() );
		if( Obj.getClassCode() == ((IGiKbSchemaObj)getSchema()).getGelCallTableObj().getClassCode() ) {
			obj = (IGiKbGelCallObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGelCall( IGiKbGelCallObj Obj ) {
		IGiKbGelCallObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelCall().deleteGelCall( null,
			obj.getGelCallRec() );
		Obj.forget();
	}

	@Override
	public void deleteGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelCallObj obj = readGelCall(TenantId,
				GelCacheId,
				GelInstId);
		if( obj != null ) {
			IGiKbGelCallEditObj editObj = (IGiKbGelCallEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGelCallEditObj)obj.beginEdit();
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
		deepDisposeGelCallByPIdx( TenantId,
				GelCacheId,
				GelInstId );
	}

	@Override
	public void deleteGelCallByTenantIdx( long TenantId )
	{
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGelCallObj> iter = dict.values().iterator();
			IGiKbGelCallObj obj;
			List<IGiKbGelCallObj> toForget = new LinkedList<IGiKbGelCallObj>();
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
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallByTenantIdx( null,
				TenantId );
		}
		deepDisposeGelCallByTenantIdx( TenantId );
	}

	@Override
	public void deleteGelCallByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( indexByGelCacheIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict = indexByGelCacheIdx.get( key );
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			Iterator<IGiKbGelCallObj> iter = dict.values().iterator();
			IGiKbGelCallObj obj;
			List<IGiKbGelCallObj> toForget = new LinkedList<IGiKbGelCallObj>();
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
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallByGelCacheIdx( null,
				TenantId,
				GelCacheId );
		}
		deepDisposeGelCallByGelCacheIdx( TenantId,
				GelCacheId );
	}

	@Override
	public void deleteGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( indexByChainIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict = indexByChainIdx.get( key );
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			Iterator<IGiKbGelCallObj> iter = dict.values().iterator();
			IGiKbGelCallObj obj;
			List<IGiKbGelCallObj> toForget = new LinkedList<IGiKbGelCallObj>();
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
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		}
		deepDisposeGelCallByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
	}

	@Override
	public void deleteGelCallByCacheIdx( long TenantId,
		long GelCacheId )
	{
		IGiKbGelCallByCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		if( indexByCacheIdx == null ) {
			indexByCacheIdx = new HashMap< IGiKbGelCallByCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( indexByCacheIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict = indexByCacheIdx.get( key );
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallByCacheIdx( null,
				TenantId,
				GelCacheId );
			Iterator<IGiKbGelCallObj> iter = dict.values().iterator();
			IGiKbGelCallObj obj;
			List<IGiKbGelCallObj> toForget = new LinkedList<IGiKbGelCallObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByCacheIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallByCacheIdx( null,
				TenantId,
				GelCacheId );
		}
		deepDisposeGelCallByCacheIdx( TenantId,
				GelCacheId );
	}

	@Override
	public void deleteGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId )
	{
		IGiKbGelCallBySeqIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newBySeqIdxKey();
		key.setOptionalSeqInstTenantId( SeqInstTenantId );
		key.setOptionalSeqInstGelCacheId( SeqInstGelCacheId );
		key.setOptionalSeqInstId( SeqInstId );
		if( indexBySeqIdx == null ) {
			indexBySeqIdx = new HashMap< IGiKbGelCallBySeqIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( indexBySeqIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict = indexBySeqIdx.get( key );
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallBySeqIdx( null,
				SeqInstTenantId,
				SeqInstGelCacheId,
				SeqInstId );
			Iterator<IGiKbGelCallObj> iter = dict.values().iterator();
			IGiKbGelCallObj obj;
			List<IGiKbGelCallObj> toForget = new LinkedList<IGiKbGelCallObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexBySeqIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallBySeqIdx( null,
				SeqInstTenantId,
				SeqInstGelCacheId,
				SeqInstId );
		}
		deepDisposeGelCallBySeqIdx( SeqInstTenantId,
				SeqInstGelCacheId,
				SeqInstId );
	}

	@Override
	public void deleteGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId )
	{
		IGiKbGelCallByCallInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByCallInstIdxKey();
		key.setOptionalCallInstTenantId( CallInstTenantId );
		key.setOptionalCallInstGelCacheId( CallInstGelCacheId );
		key.setOptionalCallInstId( CallInstId );
		if( indexByCallInstIdx == null ) {
			indexByCallInstIdx = new HashMap< IGiKbGelCallByCallInstIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( indexByCallInstIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict = indexByCallInstIdx.get( key );
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallByCallInstIdx( null,
				CallInstTenantId,
				CallInstGelCacheId,
				CallInstId );
			Iterator<IGiKbGelCallObj> iter = dict.values().iterator();
			IGiKbGelCallObj obj;
			List<IGiKbGelCallObj> toForget = new LinkedList<IGiKbGelCallObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByCallInstIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallByCallInstIdx( null,
				CallInstTenantId,
				CallInstGelCacheId,
				CallInstId );
		}
		deepDisposeGelCallByCallInstIdx( CallInstTenantId,
				CallInstGelCacheId,
				CallInstId );
	}

	@Override
	public void deleteGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId )
	{
		IGiKbGelCallByPrevInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByPrevInstIdxKey();
		key.setOptionalPrevInstTenantId( PrevInstTenantId );
		key.setOptionalPrevInstGelCacheId( PrevInstGelCacheId );
		key.setOptionalPrevInstGelInstId( PrevInstGelInstId );
		if( indexByPrevInstIdx == null ) {
			indexByPrevInstIdx = new HashMap< IGiKbGelCallByPrevInstIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( indexByPrevInstIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict = indexByPrevInstIdx.get( key );
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallByPrevInstIdx( null,
				PrevInstTenantId,
				PrevInstGelCacheId,
				PrevInstGelInstId );
			Iterator<IGiKbGelCallObj> iter = dict.values().iterator();
			IGiKbGelCallObj obj;
			List<IGiKbGelCallObj> toForget = new LinkedList<IGiKbGelCallObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByPrevInstIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallByPrevInstIdx( null,
				PrevInstTenantId,
				PrevInstGelCacheId,
				PrevInstGelInstId );
		}
		deepDisposeGelCallByPrevInstIdx( PrevInstTenantId,
				PrevInstGelCacheId,
				PrevInstGelInstId );
	}

	@Override
	public void deleteGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId )
	{
		IGiKbGelCallByNextInstIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelCall().newByNextInstIdxKey();
		key.setOptionalNextInstTenantId( NextInstTenantId );
		key.setOptionalNextInstGelCacheId( NextInstGelCacheId );
		key.setOptionalNextInstGelInstId( NextInstGelInstId );
		if( indexByNextInstIdx == null ) {
			indexByNextInstIdx = new HashMap< IGiKbGelCallByNextInstIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelCallObj > >();
		}
		if( indexByNextInstIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelCallObj> dict = indexByNextInstIdx.get( key );
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallByNextInstIdx( null,
				NextInstTenantId,
				NextInstGelCacheId,
				NextInstGelInstId );
			Iterator<IGiKbGelCallObj> iter = dict.values().iterator();
			IGiKbGelCallObj obj;
			List<IGiKbGelCallObj> toForget = new LinkedList<IGiKbGelCallObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByNextInstIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableGelCall().deleteGelCallByNextInstIdx( null,
				NextInstTenantId,
				NextInstGelCacheId,
				NextInstGelInstId );
		}
		deepDisposeGelCallByNextInstIdx( NextInstTenantId,
				NextInstGelCacheId,
				NextInstGelInstId );
	}
}
