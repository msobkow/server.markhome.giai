// Description: Java 25 Table Object implementation for Tenant.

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

public class GiKbTenantTableObj
	implements IGiKbTenantTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbTenant.CLASS_CODE;
	protected static final int backingClassCode = IGiKbTenant.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IGiKbTenantObj> members;
	private Map<$implCommaIJavaOptAtomType$, IGiKbTenantObj> allTenant;
	private Map< IGiKbTenantByClusterIdxKey,
		Map<$implCommaIJavaOptAtomType$, IGiKbTenantObj > > indexByClusterIdx;
	private Map< IGiKbTenantByUNameIdxKey,
		IGiKbTenantObj > indexByUNameIdx;
	public static String TABLE_NAME = "Tenant";
	public static String TABLE_DBNAME = "tenant";

	public GiKbTenantTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IGiKbTenantObj>();
		allTenant = null;
		indexByClusterIdx = null;
		indexByUNameIdx = null;
	}

	public GiKbTenantTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IGiKbTenantObj>();
		allTenant = null;
		indexByClusterIdx = null;
		indexByUNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbTenantTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbTenantTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allTenant = null;
		indexByClusterIdx = null;
		indexByUNameIdx = null;
		List<IGiKbTenantObj> toForget = new LinkedList<IGiKbTenantObj>();
		IGiKbTenantObj cur = null;
		Iterator<IGiKbTenantObj> iter = members.values().iterator();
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
	 *	GiKbTenantObj.
	 */
	@Override
	public IGiKbTenantObj newInstance() {
		IGiKbTenantObj inst = new GiKbTenantObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbTenantObj.
	 */
	@Override
	public IGiKbTenantEditObj newEditInstance( IGiKbTenantObj orig ) {
		IGiKbTenantEditObj edit = new GiKbTenantEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbTenantObj constructByClassCode( int backingClassCode ) {
		IGiKbTenantObj obj = null;
		if( backingClassCode == IGiKbTenant.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getTenantTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbTenantObj realiseTenant( IGiKbTenantObj Obj ) {
		IGiKbTenantObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IGiKbTenantObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbTenantObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByClusterIdx != null ) {
				IGiKbTenantByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTenant().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<$implCommaIJavaOptAtomType$, IGiKbTenantObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.remove( keepObj.getPKey() );
					if( mapClusterIdx.size() <= 0 ) {
						indexByClusterIdx.remove( keyClusterIdx );
					}
				}
			}

			if( indexByUNameIdx != null ) {
				IGiKbTenantByUNameIdxKey keyUNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTenant().newByUNameIdxKey();
				keyUNameIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUNameIdx.setRequiredTenantName( keepObj.getRequiredTenantName() );
				indexByUNameIdx.remove( keyUNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByClusterIdx != null ) {
				IGiKbTenantByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTenant().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<$implCommaIJavaOptAtomType$, IGiKbTenantObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				IGiKbTenantByUNameIdxKey keyUNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTenant().newByUNameIdxKey();
				keyUNameIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUNameIdx.setRequiredTenantName( keepObj.getRequiredTenantName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( allTenant != null ) {
				allTenant.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allTenant != null ) {
				allTenant.put( keepObj.getPKey(), keepObj );
			}

			if( indexByClusterIdx != null ) {
				IGiKbTenantByClusterIdxKey keyClusterIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTenant().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<$implCommaIJavaOptAtomType$, IGiKbTenantObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				IGiKbTenantByUNameIdxKey keyUNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryTenant().newByUNameIdxKey();
				keyUNameIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUNameIdx.setRequiredTenantName( keepObj.getRequiredTenantName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbTenantObj createTenant( IGiKbTenantObj Obj ) {
		IGiKbTenantObj obj = Obj;
		IGiKbTenant rec = obj.getTenantRec();
		schema.getGiKbBackingStore().getTableTenant().createTenant(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbTenantObj readTenant( $implCommaIJavaOptAtomType$ pkey ) {
		return( readTenant( pkey, false ) );
	}

	@Override
	public IGiKbTenantObj readTenant( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IGiKbTenantObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbTenant readRec = schema.getGiKbBackingStore().getTableTenant().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getTenantTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbTenantObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbTenantObj readCachedTenant( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbTenantObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeTenant( IGiKbTenantObj obj )
	{
		final String S_ProcName = "GiKbTenantTableObj.reallyDeepDisposeTenant() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IGiKbTenantObj existing = readCachedTenant( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbTenantByClusterIdxKey keyClusterIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTenant().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		IGiKbTenantByUNameIdxKey keyUNameIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTenant().newByUNameIdxKey();
		keyUNameIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUNameIdx.setRequiredTenantName( existing.getRequiredTenantName() );


					schema.getRuleCartTableObj().deepDisposeRuleCartByTenantIdx( existing.getRequiredId() );
		IGiKbTSecGroupObj objDelIncludedByGroup;
		List<IGiKbTSecGroupObj> arrDelIncludedByGroup = schema.getTSecGroupTableObj().readCachedTSecGroupByTenantIdx( existing.getRequiredId() );
		Iterator<IGiKbTSecGroupObj> iterDelIncludedByGroup = arrDelIncludedByGroup.iterator();
		while( iterDelIncludedByGroup.hasNext() ) {
			objDelIncludedByGroup = iterDelIncludedByGroup.next();
			if( objDelIncludedByGroup != null ) {
						schema.getTSecGrpIncTableObj().deepDisposeTSecGrpIncByIncludeIdx( objDelIncludedByGroup.getRequiredTenantId(),
							objDelIncludedByGroup.getRequiredTSecGroupId() );
			}
		}
		IGiKbTSecGroupObj objDelGrpMembs;
		List<IGiKbTSecGroupObj> arrDelGrpMembs = schema.getTSecGroupTableObj().readCachedTSecGroupByTenantIdx( existing.getRequiredId() );
		Iterator<IGiKbTSecGroupObj> iterDelGrpMembs = arrDelGrpMembs.iterator();
		while( iterDelGrpMembs.hasNext() ) {
			objDelGrpMembs = iterDelGrpMembs.next();
			if( objDelGrpMembs != null ) {
						schema.getTSecGrpMembTableObj().deepDisposeTSecGrpMembByGroupIdx( objDelGrpMembs.getRequiredTenantId(),
							objDelGrpMembs.getRequiredTSecGroupId() );
			}
		}
		IGiKbTSecGroupObj objDelGrpIncs;
		List<IGiKbTSecGroupObj> arrDelGrpIncs = schema.getTSecGroupTableObj().readCachedTSecGroupByTenantIdx( existing.getRequiredId() );
		Iterator<IGiKbTSecGroupObj> iterDelGrpIncs = arrDelGrpIncs.iterator();
		while( iterDelGrpIncs.hasNext() ) {
			objDelGrpIncs = iterDelGrpIncs.next();
			if( objDelGrpIncs != null ) {
						schema.getTSecGrpIncTableObj().deepDisposeTSecGrpIncByGroupIdx( objDelGrpIncs.getRequiredTenantId(),
							objDelGrpIncs.getRequiredTSecGroupId() );
			}
		}
					schema.getTSecGroupTableObj().deepDisposeTSecGroupByTenantIdx( existing.getRequiredId() );

		if( indexByClusterIdx != null ) {
			if( indexByClusterIdx.containsKey( keyClusterIdx ) ) {
				indexByClusterIdx.get( keyClusterIdx ).remove( pkey );
				if( indexByClusterIdx.get( keyClusterIdx ).size() <= 0 ) {
					indexByClusterIdx.remove( keyClusterIdx );
				}
			}
		}

		if( indexByUNameIdx != null ) {
			indexByUNameIdx.remove( keyUNameIdx );
		}


	}
	@Override
	public void deepDisposeTenant( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbTenantObj obj = readCachedTenant( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbTenantObj lockTenant( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbTenantObj locked = null;
		IGiKbTenant lockRec = schema.getGiKbBackingStore().getTableTenant().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getTenantTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbTenantObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockTenant", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbTenantObj> readAllTenant() {
		return( readAllTenant( false ) );
	}

	@Override
	public List<IGiKbTenantObj> readAllTenant( boolean forceRead ) {
		final String S_ProcName = "readAllTenant";
		if( ( allTenant == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbTenantObj> map = new HashMap<$implCommaIJavaOptAtomType$,IGiKbTenantObj>();
			allTenant = map;
			IGiKbTenant[] recList = schema.getGiKbBackingStore().getTableTenant().readAllDerived( null );
			IGiKbTenant rec;
			IGiKbTenantObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbTenantObj realised = (IGiKbTenantObj)obj.realise();
			}
		}
		int len = allTenant.size();
		IGiKbTenantObj arr[] = new IGiKbTenantObj[len];
		Iterator<IGiKbTenantObj> valIter = allTenant.values().iterator();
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
		ArrayList<IGiKbTenantObj> arrayList = new ArrayList<IGiKbTenantObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbTenantObj> cmp = new Comparator<IGiKbTenantObj>() {
			@Override
			public int compare( IGiKbTenantObj lhs, IGiKbTenantObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbTenantObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbTenantObj> readCachedAllTenant() {
		final String S_ProcName = "readCachedAllTenant";
		ArrayList<IGiKbTenantObj> arrayList = new ArrayList<IGiKbTenantObj>();
		if( allTenant != null ) {
			int len = allTenant.size();
			IGiKbTenantObj arr[] = new IGiKbTenantObj[len];
			Iterator<IGiKbTenantObj> valIter = allTenant.values().iterator();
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
		Comparator<IGiKbTenantObj> cmp = new Comparator<IGiKbTenantObj>() {
			public int compare( IGiKbTenantObj lhs, IGiKbTenantObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbTenantObj readTenantByIdIdx( long Id )
	{
		return( readTenantByIdIdx( Id,
			false ) );
	}

	@Override
	public IGiKbTenantObj readTenantByIdIdx( long Id, boolean forceRead )
	{
		IGiKbTenantObj obj = readTenant( Id, forceRead );
		return( obj );
	}

	@Override
	public List<IGiKbTenantObj> readTenantByClusterIdx( long ClusterId )
	{
		return( readTenantByClusterIdx( ClusterId,
			false ) );
	}

	@Override
	public List<IGiKbTenantObj> readTenantByClusterIdx( long ClusterId,
		boolean forceRead )
	{
		final String S_ProcName = "readTenantByClusterIdx";
		IGiKbTenantByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTenant().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		Map<$implCommaIJavaOptAtomType$, IGiKbTenantObj> dict;
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbTenantByClusterIdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbTenantObj > >();
		}
		if( ( ! forceRead ) && indexByClusterIdx.containsKey( key ) ) {
			dict = indexByClusterIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IGiKbTenantObj>();
			IGiKbTenantObj obj;
			IGiKbTenant[] recList = schema.getGiKbBackingStore().getTableTenant().readDerivedByClusterIdx( null,
				ClusterId );
			IGiKbTenant rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTenantTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbTenantObj realised = (IGiKbTenantObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByClusterIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbTenantObj arr[] = new IGiKbTenantObj[len];
		Iterator<IGiKbTenantObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbTenantObj> arrayList = new ArrayList<IGiKbTenantObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbTenantObj> cmp = new Comparator<IGiKbTenantObj>() {
			@Override
			public int compare( IGiKbTenantObj lhs, IGiKbTenantObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IGiKbTenantObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbTenantObj readTenantByUNameIdx( long ClusterId,
		String TenantName )
	{
		return( readTenantByUNameIdx( ClusterId,
			TenantName,
			false ) );
	}

	@Override
	public IGiKbTenantObj readTenantByUNameIdx( long ClusterId,
		String TenantName, boolean forceRead )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< IGiKbTenantByUNameIdxKey,
				IGiKbTenantObj >();
		}
		IGiKbTenantByUNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTenant().newByUNameIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredTenantName( TenantName );
		IGiKbTenantObj obj = null;
		if( ( ! forceRead ) && indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
		}
		else {
			IGiKbTenant rec = schema.getGiKbBackingStore().getTableTenant().readDerivedByUNameIdx( null,
				ClusterId,
				TenantName );
			if( rec != null ) {
				obj = schema.getTenantTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbTenantObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbTenantObj readCachedTenantByIdIdx( long Id )
	{
		IGiKbTenantObj obj = null;
		obj = readCachedTenant( Id );
		return( obj );
	}

	@Override
	public List<IGiKbTenantObj> readCachedTenantByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "readCachedTenantByClusterIdx";
		IGiKbTenantByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTenant().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		ArrayList<IGiKbTenantObj> arrayList = new ArrayList<IGiKbTenantObj>();
		if( indexByClusterIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbTenantObj> dict;
			if( indexByClusterIdx.containsKey( key ) ) {
				dict = indexByClusterIdx.get( key );
				int len = dict.size();
				IGiKbTenantObj arr[] = new IGiKbTenantObj[len];
				Iterator<IGiKbTenantObj> valIter = dict.values().iterator();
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
			IGiKbTenantObj obj;
			Iterator<IGiKbTenantObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbTenantObj> cmp = new Comparator<IGiKbTenantObj>() {
			@Override
			public int compare( IGiKbTenantObj lhs, IGiKbTenantObj rhs ) {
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
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IGiKbTenantObj readCachedTenantByUNameIdx( long ClusterId,
		String TenantName )
	{
		IGiKbTenantObj obj = null;
		IGiKbTenantByUNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTenant().newByUNameIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredTenantName( TenantName );
		if( indexByUNameIdx != null ) {
			if( indexByUNameIdx.containsKey( key ) ) {
				obj = indexByUNameIdx.get( key );
			}
			else {
				Iterator<IGiKbTenantObj> valIter = members.values().iterator();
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
			Iterator<IGiKbTenantObj> valIter = members.values().iterator();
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
	public void deepDisposeTenantByIdIdx( long Id )
	{
		IGiKbTenantObj obj = readCachedTenantByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeTenantByClusterIdx( long ClusterId )
	{
		final String S_ProcName = "deepDisposeTenantByClusterIdx";
		IGiKbTenantObj obj;
		List<IGiKbTenantObj> arrayList = readCachedTenantByClusterIdx( ClusterId );
		if( arrayList != null )  {
			Iterator<IGiKbTenantObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTenantByUNameIdx( long ClusterId,
		String TenantName )
	{
		IGiKbTenantObj obj = readCachedTenantByUNameIdx( ClusterId,
				TenantName );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbTenantObj updateTenant( IGiKbTenantObj Obj ) {
		IGiKbTenantObj obj = Obj;
		schema.getGiKbBackingStore().getTableTenant().updateTenant( null,
			Obj.getTenantRec() );
		obj = (IGiKbTenantObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteTenant( IGiKbTenantObj Obj ) {
		IGiKbTenantObj obj = Obj;
		schema.getGiKbBackingStore().getTableTenant().deleteTenant( null,
			obj.getTenantRec() );
		Obj.forget();
	}

	@Override
	public void deleteTenantByIdIdx( long Id )
	{
		IGiKbTenantObj obj = readTenant(Id);
		if( obj != null ) {
			IGiKbTenantEditObj editObj = (IGiKbTenantEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbTenantEditObj)obj.beginEdit();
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
		deepDisposeTenantByIdIdx( Id );
	}

	@Override
	public void deleteTenantByClusterIdx( long ClusterId )
	{
		IGiKbTenantByClusterIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTenant().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< IGiKbTenantByClusterIdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbTenantObj > >();
		}
		if( indexByClusterIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbTenantObj> dict = indexByClusterIdx.get( key );
			schema.getGiKbBackingStore().getTableTenant().deleteTenantByClusterIdx( null,
				ClusterId );
			Iterator<IGiKbTenantObj> iter = dict.values().iterator();
			IGiKbTenantObj obj;
			List<IGiKbTenantObj> toForget = new LinkedList<IGiKbTenantObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByClusterIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableTenant().deleteTenantByClusterIdx( null,
				ClusterId );
		}
		deepDisposeTenantByClusterIdx( ClusterId );
	}

	@Override
	public void deleteTenantByUNameIdx( long ClusterId,
		String TenantName )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< IGiKbTenantByUNameIdxKey,
				IGiKbTenantObj >();
		}
		IGiKbTenantByUNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryTenant().newByUNameIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredTenantName( TenantName );
		IGiKbTenantObj obj = null;
		if( indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
			schema.getGiKbBackingStore().getTableTenant().deleteTenantByUNameIdx( null,
				ClusterId,
				TenantName );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableTenant().deleteTenantByUNameIdx( null,
				ClusterId,
				TenantName );
		}
		deepDisposeTenantByUNameIdx( ClusterId,
				TenantName );
	}

	public IGiKbTenantObj getSystemTenant() {
		boolean transactionStarted = schema.beginTransaction();
		IGiKbTenantObj tenantObj;
		try {
			IGiKbClusterObj clusterObj = schema.getClusterTableObj().getSystemCluster();
			tenantObj = readTenantByUNameIdx( clusterObj.getRequiredId(), "system" );
			if( tenantObj == null ) {
				tenantObj = newInstance();
				IGiKbTenantEditObj tenantEdit = tenantObj.beginEdit();
				tenantEdit.setRequiredContainerCluster( clusterObj );
				tenantEdit.setRequiredTenantName( "system" );
				tenantObj = tenantEdit.create();
			}
			if( transactionStarted ) {
				schema.commit();
			}
		}
		catch( RuntimeException e ) {
			if( transactionStarted ) {
				try {
					schema.rollback();
				}
				catch( Exception e2 ) {
				}
			}
			throw e;
		}
		return( tenantObj );
	}
}
