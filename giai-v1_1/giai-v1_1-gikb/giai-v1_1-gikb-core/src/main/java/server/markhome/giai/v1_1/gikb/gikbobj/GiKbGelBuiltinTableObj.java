// Description: Java 25 Table Object implementation for GelBuiltin.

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

public class GiKbGelBuiltinTableObj
	implements IGiKbGelBuiltinTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbGelBuiltin.CLASS_CODE;
	protected static final int backingClassCode = IGiKbGelBuiltin.CLASS_CODE;
	private Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj> members;
	private Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj> allGelBuiltin;
	private Map< IGiKbGelInstructionByTenantIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > > indexByTenantIdx;
	private Map< IGiKbGelInstructionByGelCacheIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > > indexByGelCacheIdx;
	private Map< IGiKbGelInstructionByChainIdxKey,
		Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > > indexByChainIdx;
	public static String TABLE_NAME = "GelBuiltin";
	public static String TABLE_DBNAME = "gelbuiltin";

	public GiKbGelBuiltinTableObj() {
		schema = null;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj>();
		allGelBuiltin = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
	}

	public GiKbGelBuiltinTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj>();
		allGelBuiltin = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbGelBuiltinTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbGelBuiltinTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allGelBuiltin = null;
		indexByTenantIdx = null;
		indexByGelCacheIdx = null;
		indexByChainIdx = null;
		List<IGiKbGelBuiltinObj> toForget = new LinkedList<IGiKbGelBuiltinObj>();
		IGiKbGelBuiltinObj cur = null;
		Iterator<IGiKbGelBuiltinObj> iter = members.values().iterator();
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
	 *	GiKbGelBuiltinObj.
	 */
	@Override
	public IGiKbGelBuiltinObj newInstance() {
		IGiKbGelBuiltinObj inst = new GiKbGelBuiltinObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbGelBuiltinObj.
	 */
	@Override
	public IGiKbGelBuiltinEditObj newEditInstance( IGiKbGelBuiltinObj orig ) {
		IGiKbGelBuiltinEditObj edit = new GiKbGelBuiltinEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbGelBuiltinObj realiseGelBuiltin( IGiKbGelBuiltinObj Obj ) {
		IGiKbGelBuiltinObj obj = Obj;
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelBuiltinObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbGelBuiltinObj existingObj = members.get( pkey );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					indexByChainIdx.remove( keyChainIdx );
				}
			}
			// Keep passing the new object because it's the one with the record
			// that the base table needs to copy to the existing object from
			// the cache.
			keepObj = (IGiKbGelBuiltinObj)schema.getGelInstructionTableObj().realiseGelInstruction( Obj );

			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allGelBuiltin != null ) {
				allGelBuiltin.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj = (IGiKbGelBuiltinObj)schema.getGelInstructionTableObj().realiseGelInstruction( keepObj );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGelBuiltin != null ) {
				allGelBuiltin.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbGelInstructionByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByGelCacheIdx != null ) {
				IGiKbGelInstructionByGelCacheIdxKey keyGelCacheIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
				keyGelCacheIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyGelCacheIdx.setRequiredGelCacheId( keepObj.getRequiredGelCacheId() );
				Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > mapGelCacheIdx = indexByGelCacheIdx.get( keyGelCacheIdx );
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
				Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > mapChainIdx = indexByChainIdx.get( keyChainIdx );
				if( mapChainIdx != null ) {
					mapChainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbGelBuiltinObj createGelBuiltin( IGiKbGelBuiltinObj Obj ) {
		IGiKbGelBuiltinObj obj = Obj;
		IGiKbGelBuiltin rec = obj.getGelBuiltinRec();
		schema.getGiKbBackingStore().getTableGelBuiltin().createGelBuiltin(
			null,
			rec );
		obj.copyRecToPKey();
		if( obj.getClassCode() == runtimeClassCode ) {
			obj = (IGiKbGelBuiltinObj)(obj.realise());
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbGelBuiltinObj readGelBuiltin( IGiKbGelInstructionPKey pkey ) {
		return( readGelBuiltin( pkey, false ) );
	}

	@Override
	public IGiKbGelBuiltinObj readGelBuiltin( IGiKbGelInstructionPKey pkey, boolean forceRead ) {
		IGiKbGelBuiltinObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbGelBuiltin readRec = schema.getGiKbBackingStore().getTableGelBuiltin().readDerivedByPIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredGelCacheId(),
						pkey.getRequiredGelInstId() );
			if( readRec != null ) {
				obj = (IGiKbGelBuiltinObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbGelBuiltinObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbGelBuiltinObj readGelBuiltin( long TenantId,
		long GelCacheId,
		long GelInstId ) {
		return( readGelBuiltin( TenantId,
			GelCacheId,
			GelInstId, false ) );
	}

	@Override
	public IGiKbGelBuiltinObj readGelBuiltin( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead ) {
		IGiKbGelBuiltinObj obj = null;
		IGiKbGelBuiltin readRec = schema.getGiKbBackingStore().getTableGelBuiltin().readDerivedByPIdx( null,
			TenantId,
			GelCacheId,
			GelInstId );
		if( readRec != null ) {
				obj = (IGiKbGelBuiltinObj)schema.getGelInstructionTableObj().constructByClassCode( readRec.getClassCode() );
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbGelBuiltinObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbGelBuiltinObj readCachedGelBuiltin( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelBuiltinObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeGelBuiltin( IGiKbGelBuiltinObj obj )
	{
		final String S_ProcName = "GiKbGelBuiltinTableObj.reallyDeepDisposeGelBuiltin() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbGelInstructionPKey pkey = obj.getPKey();
		IGiKbGelBuiltinObj existing = readCachedGelBuiltin( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );



		schema.getGelInstructionTableObj().reallyDeepDisposeGelInstruction( obj );
	}
	@Override
	public void deepDisposeGelBuiltin( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelBuiltinObj obj = readCachedGelBuiltin( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbGelBuiltinObj lockGelBuiltin( IGiKbGelInstructionPKey pkey ) {
		IGiKbGelBuiltinObj locked = null;
		IGiKbGelBuiltin lockRec = schema.getGiKbBackingStore().getTableGelBuiltin().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = (IGiKbGelBuiltinObj)schema.getGelInstructionTableObj().constructByClassCode( lockRec.getClassCode() );
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbGelBuiltinObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockGelBuiltin", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbGelBuiltinObj> readAllGelBuiltin() {
		return( readAllGelBuiltin( false ) );
	}

	@Override
	public List<IGiKbGelBuiltinObj> readAllGelBuiltin( boolean forceRead ) {
		final String S_ProcName = "readAllGelBuiltin";
		if( ( allGelBuiltin == null ) || forceRead ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj> map = new HashMap<IGiKbGelInstructionPKey,IGiKbGelBuiltinObj>();
			allGelBuiltin = map;
			IGiKbGelBuiltin[] recList = schema.getGiKbBackingStore().getTableGelBuiltin().readAllDerived( null );
			IGiKbGelBuiltin rec;
			IGiKbGelBuiltinObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelBuiltinObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelBuiltinObj realised = (IGiKbGelBuiltinObj)obj.realise();
			}
		}
		int len = allGelBuiltin.size();
		IGiKbGelBuiltinObj arr[] = new IGiKbGelBuiltinObj[len];
		Iterator<IGiKbGelBuiltinObj> valIter = allGelBuiltin.values().iterator();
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
		ArrayList<IGiKbGelBuiltinObj> arrayList = new ArrayList<IGiKbGelBuiltinObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelBuiltinObj> cmp = new Comparator<IGiKbGelBuiltinObj>() {
			@Override
			public int compare( IGiKbGelBuiltinObj lhs, IGiKbGelBuiltinObj rhs ) {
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
		List<IGiKbGelBuiltinObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelBuiltinObj> readCachedAllGelBuiltin() {
		final String S_ProcName = "readCachedAllGelBuiltin";
		ArrayList<IGiKbGelBuiltinObj> arrayList = new ArrayList<IGiKbGelBuiltinObj>();
		if( allGelBuiltin != null ) {
			int len = allGelBuiltin.size();
			IGiKbGelBuiltinObj arr[] = new IGiKbGelBuiltinObj[len];
			Iterator<IGiKbGelBuiltinObj> valIter = allGelBuiltin.values().iterator();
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
		Comparator<IGiKbGelBuiltinObj> cmp = new Comparator<IGiKbGelBuiltinObj>() {
			public int compare( IGiKbGelBuiltinObj lhs, IGiKbGelBuiltinObj rhs ) {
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
	public IGiKbGelBuiltinObj readGelBuiltinByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		return( readGelBuiltinByPIdx( TenantId,
			GelCacheId,
			GelInstId,
			false ) );
	}

	@Override
	public IGiKbGelBuiltinObj readGelBuiltinByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId, boolean forceRead )
	{
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		IGiKbGelBuiltinObj obj = readGelBuiltin( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbGelBuiltinObj> readGelBuiltinByTenantIdx( long TenantId )
	{
		return( readGelBuiltinByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbGelBuiltinObj> readGelBuiltinByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelBuiltinByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelBuiltinObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelBuiltinObj realised = (IGiKbGelBuiltinObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelBuiltinObj arr[] = new IGiKbGelBuiltinObj[len];
		Iterator<IGiKbGelBuiltinObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelBuiltinObj> arrayList = new ArrayList<IGiKbGelBuiltinObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelBuiltinObj> cmp = new Comparator<IGiKbGelBuiltinObj>() {
			@Override
			public int compare( IGiKbGelBuiltinObj lhs, IGiKbGelBuiltinObj rhs ) {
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
		List<IGiKbGelBuiltinObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelBuiltinObj> readGelBuiltinByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		return( readGelBuiltinByGelCacheIdx( TenantId,
			GelCacheId,
			false ) );
	}

	@Override
	public List<IGiKbGelBuiltinObj> readGelBuiltinByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelBuiltinByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj> dict;
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > >();
		}
		if( ( ! forceRead ) && indexByGelCacheIdx.containsKey( key ) ) {
			dict = indexByGelCacheIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelBuiltinObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelBuiltinObj realised = (IGiKbGelBuiltinObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByGelCacheIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelBuiltinObj arr[] = new IGiKbGelBuiltinObj[len];
		Iterator<IGiKbGelBuiltinObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelBuiltinObj> arrayList = new ArrayList<IGiKbGelBuiltinObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelBuiltinObj> cmp = new Comparator<IGiKbGelBuiltinObj>() {
			@Override
			public int compare( IGiKbGelBuiltinObj lhs, IGiKbGelBuiltinObj rhs ) {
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
		List<IGiKbGelBuiltinObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbGelBuiltinObj> readGelBuiltinByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		return( readGelBuiltinByChainIdx( ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId,
			false ) );
	}

	@Override
	public List<IGiKbGelBuiltinObj> readGelBuiltinByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelBuiltinByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj> dict;
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > >();
		}
		if( ( ! forceRead ) && indexByChainIdx.containsKey( key ) ) {
			dict = indexByChainIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj>();
			IGiKbGelInstructionObj obj;
			IGiKbGelInstruction[] recList = schema.getGiKbBackingStore().getTableGelInstruction().readDerivedByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			IGiKbGelInstruction rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = (IGiKbGelBuiltinObj)schema.getGelInstructionTableObj().constructByClassCode( rec.getClassCode() );
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbGelBuiltinObj realised = (IGiKbGelBuiltinObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByChainIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbGelBuiltinObj arr[] = new IGiKbGelBuiltinObj[len];
		Iterator<IGiKbGelBuiltinObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbGelBuiltinObj> arrayList = new ArrayList<IGiKbGelBuiltinObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbGelBuiltinObj> cmp = new Comparator<IGiKbGelBuiltinObj>() {
			@Override
			public int compare( IGiKbGelBuiltinObj lhs, IGiKbGelBuiltinObj rhs ) {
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
		List<IGiKbGelBuiltinObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbGelBuiltinObj readCachedGelBuiltinByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelBuiltinObj obj = null;
		IGiKbGelInstructionPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		pkey.setRequiredGelInstId( GelInstId );
		obj = readCachedGelBuiltin( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbGelBuiltinObj> readCachedGelBuiltinByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGelBuiltinByTenantIdx";
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbGelBuiltinObj> arrayList = new ArrayList<IGiKbGelBuiltinObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbGelBuiltinObj arr[] = new IGiKbGelBuiltinObj[len];
				Iterator<IGiKbGelBuiltinObj> valIter = dict.values().iterator();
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
			IGiKbGelBuiltinObj obj;
			Iterator<IGiKbGelBuiltinObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelBuiltinObj> cmp = new Comparator<IGiKbGelBuiltinObj>() {
			@Override
			public int compare( IGiKbGelBuiltinObj lhs, IGiKbGelBuiltinObj rhs ) {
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
	public List<IGiKbGelBuiltinObj> readCachedGelBuiltinByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "readCachedGelBuiltinByGelCacheIdx";
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		ArrayList<IGiKbGelBuiltinObj> arrayList = new ArrayList<IGiKbGelBuiltinObj>();
		if( indexByGelCacheIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj> dict;
			if( indexByGelCacheIdx.containsKey( key ) ) {
				dict = indexByGelCacheIdx.get( key );
				int len = dict.size();
				IGiKbGelBuiltinObj arr[] = new IGiKbGelBuiltinObj[len];
				Iterator<IGiKbGelBuiltinObj> valIter = dict.values().iterator();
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
			IGiKbGelBuiltinObj obj;
			Iterator<IGiKbGelBuiltinObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelBuiltinObj> cmp = new Comparator<IGiKbGelBuiltinObj>() {
			@Override
			public int compare( IGiKbGelBuiltinObj lhs, IGiKbGelBuiltinObj rhs ) {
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
	public List<IGiKbGelBuiltinObj> readCachedGelBuiltinByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "readCachedGelBuiltinByChainIdx";
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		ArrayList<IGiKbGelBuiltinObj> arrayList = new ArrayList<IGiKbGelBuiltinObj>();
		if( indexByChainIdx != null ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj> dict;
			if( indexByChainIdx.containsKey( key ) ) {
				dict = indexByChainIdx.get( key );
				int len = dict.size();
				IGiKbGelBuiltinObj arr[] = new IGiKbGelBuiltinObj[len];
				Iterator<IGiKbGelBuiltinObj> valIter = dict.values().iterator();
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
			IGiKbGelBuiltinObj obj;
			Iterator<IGiKbGelBuiltinObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbGelBuiltinObj> cmp = new Comparator<IGiKbGelBuiltinObj>() {
			@Override
			public int compare( IGiKbGelBuiltinObj lhs, IGiKbGelBuiltinObj rhs ) {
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
	public void deepDisposeGelBuiltinByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelBuiltinObj obj = readCachedGelBuiltinByPIdx( TenantId,
				GelCacheId,
				GelInstId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeGelBuiltinByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGelBuiltinByTenantIdx";
		IGiKbGelBuiltinObj obj;
		List<IGiKbGelBuiltinObj> arrayList = readCachedGelBuiltinByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbGelBuiltinObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelBuiltinByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "deepDisposeGelBuiltinByGelCacheIdx";
		IGiKbGelBuiltinObj obj;
		List<IGiKbGelBuiltinObj> arrayList = readCachedGelBuiltinByGelCacheIdx( TenantId,
				GelCacheId );
		if( arrayList != null )  {
			Iterator<IGiKbGelBuiltinObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeGelBuiltinByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "deepDisposeGelBuiltinByChainIdx";
		IGiKbGelBuiltinObj obj;
		List<IGiKbGelBuiltinObj> arrayList = readCachedGelBuiltinByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		if( arrayList != null )  {
			Iterator<IGiKbGelBuiltinObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbGelBuiltinObj updateGelBuiltin( IGiKbGelBuiltinObj Obj ) {
		IGiKbGelBuiltinObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelBuiltin().updateGelBuiltin( null,
			Obj.getGelBuiltinRec() );
		if( Obj.getClassCode() == ((IGiKbSchemaObj)getSchema()).getGelBuiltinTableObj().getClassCode() ) {
			obj = (IGiKbGelBuiltinObj)Obj.realise();
		}
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteGelBuiltin( IGiKbGelBuiltinObj Obj ) {
		IGiKbGelBuiltinObj obj = Obj;
		schema.getGiKbBackingStore().getTableGelBuiltin().deleteGelBuiltin( null,
			obj.getGelBuiltinRec() );
		Obj.forget();
	}

	@Override
	public void deleteGelBuiltinByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		IGiKbGelBuiltinObj obj = readGelBuiltin(TenantId,
				GelCacheId,
				GelInstId);
		if( obj != null ) {
			IGiKbGelBuiltinEditObj editObj = (IGiKbGelBuiltinEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbGelBuiltinEditObj)obj.beginEdit();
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
		deepDisposeGelBuiltinByPIdx( TenantId,
				GelCacheId,
				GelInstId );
	}

	@Override
	public void deleteGelBuiltinByTenantIdx( long TenantId )
	{
		IGiKbGelInstructionByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbGelInstructionByTenantIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableGelBuiltin().deleteGelBuiltinByTenantIdx( null,
				TenantId );
			Iterator<IGiKbGelBuiltinObj> iter = dict.values().iterator();
			IGiKbGelBuiltinObj obj;
			List<IGiKbGelBuiltinObj> toForget = new LinkedList<IGiKbGelBuiltinObj>();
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
			schema.getGiKbBackingStore().getTableGelBuiltin().deleteGelBuiltinByTenantIdx( null,
				TenantId );
		}
		deepDisposeGelBuiltinByTenantIdx( TenantId );
	}

	@Override
	public void deleteGelBuiltinByGelCacheIdx( long TenantId,
		long GelCacheId )
	{
		IGiKbGelInstructionByGelCacheIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		if( indexByGelCacheIdx == null ) {
			indexByGelCacheIdx = new HashMap< IGiKbGelInstructionByGelCacheIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > >();
		}
		if( indexByGelCacheIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj> dict = indexByGelCacheIdx.get( key );
			schema.getGiKbBackingStore().getTableGelBuiltin().deleteGelBuiltinByGelCacheIdx( null,
				TenantId,
				GelCacheId );
			Iterator<IGiKbGelBuiltinObj> iter = dict.values().iterator();
			IGiKbGelBuiltinObj obj;
			List<IGiKbGelBuiltinObj> toForget = new LinkedList<IGiKbGelBuiltinObj>();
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
			schema.getGiKbBackingStore().getTableGelBuiltin().deleteGelBuiltinByGelCacheIdx( null,
				TenantId,
				GelCacheId );
		}
		deepDisposeGelBuiltinByGelCacheIdx( TenantId,
				GelCacheId );
	}

	@Override
	public void deleteGelBuiltinByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		IGiKbGelInstructionByChainIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( ChainInstTenantId );
		key.setOptionalChainInstGelCacheId( ChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( ChainInstGelInstId );
		if( indexByChainIdx == null ) {
			indexByChainIdx = new HashMap< IGiKbGelInstructionByChainIdxKey,
				Map< IGiKbGelInstructionPKey, IGiKbGelBuiltinObj > >();
		}
		if( indexByChainIdx.containsKey( key ) ) {
			Map<IGiKbGelInstructionPKey, IGiKbGelBuiltinObj> dict = indexByChainIdx.get( key );
			schema.getGiKbBackingStore().getTableGelBuiltin().deleteGelBuiltinByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
			Iterator<IGiKbGelBuiltinObj> iter = dict.values().iterator();
			IGiKbGelBuiltinObj obj;
			List<IGiKbGelBuiltinObj> toForget = new LinkedList<IGiKbGelBuiltinObj>();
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
			schema.getGiKbBackingStore().getTableGelBuiltin().deleteGelBuiltinByChainIdx( null,
				ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
		}
		deepDisposeGelBuiltinByChainIdx( ChainInstTenantId,
				ChainInstGelCacheId,
				ChainInstGelInstId );
	}
}
