// Description: Java 25 Table Object implementation for RuleCart.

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

public class GiKbRuleCartTableObj
	implements IGiKbRuleCartTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbRuleCart.CLASS_CODE;
	protected static final int backingClassCode = IGiKbRuleCart.CLASS_CODE;
	private Map<IGiKbRuleCartPKey, IGiKbRuleCartObj> members;
	private Map<IGiKbRuleCartPKey, IGiKbRuleCartObj> allRuleCart;
	private Map< IGiKbRuleCartByTenantIdxKey,
		Map<IGiKbRuleCartPKey, IGiKbRuleCartObj > > indexByTenantIdx;
	private Map< IGiKbRuleCartByNameIdxKey,
		IGiKbRuleCartObj > indexByNameIdx;
	public static String TABLE_NAME = "RuleCart";
	public static String TABLE_DBNAME = "kbrulecart";

	public GiKbRuleCartTableObj() {
		schema = null;
		members = new HashMap<IGiKbRuleCartPKey, IGiKbRuleCartObj>();
		allRuleCart = null;
		indexByTenantIdx = null;
		indexByNameIdx = null;
	}

	public GiKbRuleCartTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<IGiKbRuleCartPKey, IGiKbRuleCartObj>();
		allRuleCart = null;
		indexByTenantIdx = null;
		indexByNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbRuleCartTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbRuleCartTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allRuleCart = null;
		indexByTenantIdx = null;
		indexByNameIdx = null;
		List<IGiKbRuleCartObj> toForget = new LinkedList<IGiKbRuleCartObj>();
		IGiKbRuleCartObj cur = null;
		Iterator<IGiKbRuleCartObj> iter = members.values().iterator();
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
	 *	GiKbRuleCartObj.
	 */
	@Override
	public IGiKbRuleCartObj newInstance() {
		IGiKbRuleCartObj inst = new GiKbRuleCartObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbRuleCartObj.
	 */
	@Override
	public IGiKbRuleCartEditObj newEditInstance( IGiKbRuleCartObj orig ) {
		IGiKbRuleCartEditObj edit = new GiKbRuleCartEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbRuleCartObj constructByClassCode( int backingClassCode ) {
		IGiKbRuleCartObj obj = null;
		if( backingClassCode == IGiKbRuleCart.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getRuleCartTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbRuleCartObj realiseRuleCart( IGiKbRuleCartObj Obj ) {
		IGiKbRuleCartObj obj = Obj;
		IGiKbRuleCartPKey pkey = obj.getPKey();
		IGiKbRuleCartObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbRuleCartObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IGiKbRuleCartByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbRuleCartPKey, IGiKbRuleCartObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByNameIdx != null ) {
				IGiKbRuleCartByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newByNameIdxKey();
				keyNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IGiKbRuleCartByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbRuleCartPKey, IGiKbRuleCartObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IGiKbRuleCartByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newByNameIdxKey();
				keyNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( allRuleCart != null ) {
				allRuleCart.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allRuleCart != null ) {
				allRuleCart.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IGiKbRuleCartByTenantIdxKey keyTenantIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<IGiKbRuleCartPKey, IGiKbRuleCartObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IGiKbRuleCartByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newByNameIdxKey();
				keyNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbRuleCartObj createRuleCart( IGiKbRuleCartObj Obj ) {
		IGiKbRuleCartObj obj = Obj;
		IGiKbRuleCart rec = obj.getRuleCartRec();
		schema.getGiKbBackingStore().getTableRuleCart().createRuleCart(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbRuleCartObj readRuleCart( IGiKbRuleCartPKey pkey ) {
		return( readRuleCart( pkey, false ) );
	}

	@Override
	public IGiKbRuleCartObj readRuleCart( IGiKbRuleCartPKey pkey, boolean forceRead ) {
		IGiKbRuleCartObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbRuleCart readRec = schema.getGiKbBackingStore().getTableRuleCart().readDerivedByIdIdx( null,
						pkey.getRequiredTenantId(),
						pkey.getRequiredId() );
			if( readRec != null ) {
				obj = schema.getRuleCartTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbRuleCartObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbRuleCartObj readRuleCart( long TenantId,
		long Id ) {
		return( readRuleCart( TenantId,
			Id, false ) );
	}

	@Override
	public IGiKbRuleCartObj readRuleCart( long TenantId,
		long Id, boolean forceRead ) {
		IGiKbRuleCartObj obj = null;
		IGiKbRuleCart readRec = schema.getGiKbBackingStore().getTableRuleCart().readDerivedByIdIdx( null,
			TenantId,
			Id );
		if( readRec != null ) {
				obj = schema.getRuleCartTableObj().newInstance();
			obj.setPKey( readRec.getPKey() );
			obj.setRec( readRec );
			obj = (IGiKbRuleCartObj)obj.realise();
		}
		return( obj );
	}

	@Override
	public IGiKbRuleCartObj readCachedRuleCart( IGiKbRuleCartPKey pkey ) {
		IGiKbRuleCartObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeRuleCart( IGiKbRuleCartObj obj )
	{
		final String S_ProcName = "GiKbRuleCartTableObj.reallyDeepDisposeRuleCart() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		IGiKbRuleCartPKey pkey = obj.getPKey();
		IGiKbRuleCartObj existing = readCachedRuleCart( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbRuleCartByTenantIdxKey keyTenantIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IGiKbRuleCartByNameIdxKey keyNameIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newByNameIdxKey();
		keyNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyNameIdx.setRequiredName( existing.getRequiredName() );


					schema.getGenItemTableObj().deepDisposeGenItemByCartIdx( existing.getRequiredTenantId(),
						existing.getRequiredId() );

		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexByNameIdx != null ) {
			indexByNameIdx.remove( keyNameIdx );
		}


	}
	@Override
	public void deepDisposeRuleCart( IGiKbRuleCartPKey pkey ) {
		IGiKbRuleCartObj obj = readCachedRuleCart( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbRuleCartObj lockRuleCart( IGiKbRuleCartPKey pkey ) {
		IGiKbRuleCartObj locked = null;
		IGiKbRuleCart lockRec = schema.getGiKbBackingStore().getTableRuleCart().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getRuleCartTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbRuleCartObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockRuleCart", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbRuleCartObj> readAllRuleCart() {
		return( readAllRuleCart( false ) );
	}

	@Override
	public List<IGiKbRuleCartObj> readAllRuleCart( boolean forceRead ) {
		final String S_ProcName = "readAllRuleCart";
		if( ( allRuleCart == null ) || forceRead ) {
			Map<IGiKbRuleCartPKey, IGiKbRuleCartObj> map = new HashMap<IGiKbRuleCartPKey,IGiKbRuleCartObj>();
			allRuleCart = map;
			IGiKbRuleCart[] recList = schema.getGiKbBackingStore().getTableRuleCart().readAllDerived( null );
			IGiKbRuleCart rec;
			IGiKbRuleCartObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbRuleCartObj realised = (IGiKbRuleCartObj)obj.realise();
			}
		}
		int len = allRuleCart.size();
		IGiKbRuleCartObj arr[] = new IGiKbRuleCartObj[len];
		Iterator<IGiKbRuleCartObj> valIter = allRuleCart.values().iterator();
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
		ArrayList<IGiKbRuleCartObj> arrayList = new ArrayList<IGiKbRuleCartObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbRuleCartObj> cmp = new Comparator<IGiKbRuleCartObj>() {
			@Override
			public int compare( IGiKbRuleCartObj lhs, IGiKbRuleCartObj rhs ) {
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
					IGiKbRuleCartPKey lhsPKey = lhs.getPKey();
					IGiKbRuleCartPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbRuleCartObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbRuleCartObj> readCachedAllRuleCart() {
		final String S_ProcName = "readCachedAllRuleCart";
		ArrayList<IGiKbRuleCartObj> arrayList = new ArrayList<IGiKbRuleCartObj>();
		if( allRuleCart != null ) {
			int len = allRuleCart.size();
			IGiKbRuleCartObj arr[] = new IGiKbRuleCartObj[len];
			Iterator<IGiKbRuleCartObj> valIter = allRuleCart.values().iterator();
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
		Comparator<IGiKbRuleCartObj> cmp = new Comparator<IGiKbRuleCartObj>() {
			public int compare( IGiKbRuleCartObj lhs, IGiKbRuleCartObj rhs ) {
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
					IGiKbRuleCartPKey lhsPKey = lhs.getPKey();
					IGiKbRuleCartPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbRuleCartObj readRuleCartByIdIdx( long TenantId,
		long Id )
	{
		return( readRuleCartByIdIdx( TenantId,
			Id,
			false ) );
	}

	@Override
	public IGiKbRuleCartObj readRuleCartByIdIdx( long TenantId,
		long Id, boolean forceRead )
	{
		IGiKbRuleCartPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		IGiKbRuleCartObj obj = readRuleCart( pkey, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbRuleCartObj> readRuleCartByTenantIdx( long TenantId )
	{
		return( readRuleCartByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IGiKbRuleCartObj> readRuleCartByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readRuleCartByTenantIdx";
		IGiKbRuleCartByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<IGiKbRuleCartPKey, IGiKbRuleCartObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbRuleCartByTenantIdxKey,
				Map< IGiKbRuleCartPKey, IGiKbRuleCartObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<IGiKbRuleCartPKey, IGiKbRuleCartObj>();
			IGiKbRuleCartObj obj;
			IGiKbRuleCart[] recList = schema.getGiKbBackingStore().getTableRuleCart().readDerivedByTenantIdx( null,
				TenantId );
			IGiKbRuleCart rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getRuleCartTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbRuleCartObj realised = (IGiKbRuleCartObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbRuleCartObj arr[] = new IGiKbRuleCartObj[len];
		Iterator<IGiKbRuleCartObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbRuleCartObj> arrayList = new ArrayList<IGiKbRuleCartObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbRuleCartObj> cmp = new Comparator<IGiKbRuleCartObj>() {
			@Override
			public int compare( IGiKbRuleCartObj lhs, IGiKbRuleCartObj rhs ) {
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
					IGiKbRuleCartPKey lhsPKey = lhs.getPKey();
					IGiKbRuleCartPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbRuleCartObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbRuleCartObj readRuleCartByNameIdx( long TenantId,
		String Name )
	{
		return( readRuleCartByNameIdx( TenantId,
			Name,
			false ) );
	}

	@Override
	public IGiKbRuleCartObj readRuleCartByNameIdx( long TenantId,
		String Name, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IGiKbRuleCartByNameIdxKey,
				IGiKbRuleCartObj >();
		}
		IGiKbRuleCartByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newByNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredName( Name );
		IGiKbRuleCartObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			IGiKbRuleCart rec = schema.getGiKbBackingStore().getTableRuleCart().readDerivedByNameIdx( null,
				TenantId,
				Name );
			if( rec != null ) {
				obj = schema.getRuleCartTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbRuleCartObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbRuleCartObj readCachedRuleCartByIdIdx( long TenantId,
		long Id )
	{
		IGiKbRuleCartObj obj = null;
		IGiKbRuleCartPKey pkey = schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		obj = readCachedRuleCart( pkey );
		return( obj );
	}

	@Override
	public List<IGiKbRuleCartObj> readCachedRuleCartByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedRuleCartByTenantIdx";
		IGiKbRuleCartByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IGiKbRuleCartObj> arrayList = new ArrayList<IGiKbRuleCartObj>();
		if( indexByTenantIdx != null ) {
			Map<IGiKbRuleCartPKey, IGiKbRuleCartObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IGiKbRuleCartObj arr[] = new IGiKbRuleCartObj[len];
				Iterator<IGiKbRuleCartObj> valIter = dict.values().iterator();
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
			IGiKbRuleCartObj obj;
			Iterator<IGiKbRuleCartObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbRuleCartObj> cmp = new Comparator<IGiKbRuleCartObj>() {
			@Override
			public int compare( IGiKbRuleCartObj lhs, IGiKbRuleCartObj rhs ) {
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
					IGiKbRuleCartPKey lhsPKey = lhs.getPKey();
					IGiKbRuleCartPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbRuleCartObj readCachedRuleCartByNameIdx( long TenantId,
		String Name )
	{
		IGiKbRuleCartObj obj = null;
		IGiKbRuleCartByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newByNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredName( Name );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<IGiKbRuleCartObj> valIter = members.values().iterator();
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
			Iterator<IGiKbRuleCartObj> valIter = members.values().iterator();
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
	public void deepDisposeRuleCartByIdIdx( long TenantId,
		long Id )
	{
		IGiKbRuleCartObj obj = readCachedRuleCartByIdIdx( TenantId,
				Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeRuleCartByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeRuleCartByTenantIdx";
		IGiKbRuleCartObj obj;
		List<IGiKbRuleCartObj> arrayList = readCachedRuleCartByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IGiKbRuleCartObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeRuleCartByNameIdx( long TenantId,
		String Name )
	{
		IGiKbRuleCartObj obj = readCachedRuleCartByNameIdx( TenantId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbRuleCartObj updateRuleCart( IGiKbRuleCartObj Obj ) {
		IGiKbRuleCartObj obj = Obj;
		schema.getGiKbBackingStore().getTableRuleCart().updateRuleCart( null,
			Obj.getRuleCartRec() );
		obj = (IGiKbRuleCartObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteRuleCart( IGiKbRuleCartObj Obj ) {
		IGiKbRuleCartObj obj = Obj;
		schema.getGiKbBackingStore().getTableRuleCart().deleteRuleCart( null,
			obj.getRuleCartRec() );
		Obj.forget();
	}

	@Override
	public void deleteRuleCartByIdIdx( long TenantId,
		long Id )
	{
		IGiKbRuleCartObj obj = readRuleCart(TenantId,
				Id);
		if( obj != null ) {
			IGiKbRuleCartEditObj editObj = (IGiKbRuleCartEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbRuleCartEditObj)obj.beginEdit();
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
		deepDisposeRuleCartByIdIdx( TenantId,
				Id );
	}

	@Override
	public void deleteRuleCartByTenantIdx( long TenantId )
	{
		IGiKbRuleCartByTenantIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IGiKbRuleCartByTenantIdxKey,
				Map< IGiKbRuleCartPKey, IGiKbRuleCartObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<IGiKbRuleCartPKey, IGiKbRuleCartObj> dict = indexByTenantIdx.get( key );
			schema.getGiKbBackingStore().getTableRuleCart().deleteRuleCartByTenantIdx( null,
				TenantId );
			Iterator<IGiKbRuleCartObj> iter = dict.values().iterator();
			IGiKbRuleCartObj obj;
			List<IGiKbRuleCartObj> toForget = new LinkedList<IGiKbRuleCartObj>();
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
			schema.getGiKbBackingStore().getTableRuleCart().deleteRuleCartByTenantIdx( null,
				TenantId );
		}
		deepDisposeRuleCartByTenantIdx( TenantId );
	}

	@Override
	public void deleteRuleCartByNameIdx( long TenantId,
		String Name )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IGiKbRuleCartByNameIdxKey,
				IGiKbRuleCartObj >();
		}
		IGiKbRuleCartByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryRuleCart().newByNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredName( Name );
		IGiKbRuleCartObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			schema.getGiKbBackingStore().getTableRuleCart().deleteRuleCartByNameIdx( null,
				TenantId,
				Name );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableRuleCart().deleteRuleCartByNameIdx( null,
				TenantId,
				Name );
		}
		deepDisposeRuleCartByNameIdx( TenantId,
				Name );
	}
}
