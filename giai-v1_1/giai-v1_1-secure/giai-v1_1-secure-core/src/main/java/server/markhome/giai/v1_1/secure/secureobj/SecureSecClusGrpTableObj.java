// Description: Java 25 Table Object implementation for SecClusGrp.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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

package server.markhome.giai.v1_1.secure.secureobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.secure.secureprot.*;
import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.secure.secureprotobj.*;

public class SecureSecClusGrpTableObj
	implements ISecureSecClusGrpTableObj
{
	protected IBusModelSchemaObj schema;
	protected static int runtimeClassCode = ISecureSecClusGrp.CLASS_CODE;
	protected static final int backingClassCode = ISecureSecClusGrp.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj> members;
	private Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj> allSecClusGrp;
	private Map< ISecureSecClusGrpByClusterIdxKey,
		Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj > > indexByClusterIdx;
	private Map< ISecureSecClusGrpByNameIdxKey,
		Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj > > indexByNameIdx;
	private Map< ISecureSecClusGrpByUNameIdxKey,
		ISecureSecClusGrpObj > indexByUNameIdx;
	public static String TABLE_NAME = "SecClusGrp";
	public static String TABLE_DBNAME = "secclusgrp";

	public SecureSecClusGrpTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj>();
		allSecClusGrp = null;
		indexByClusterIdx = null;
		indexByNameIdx = null;
		indexByUNameIdx = null;
	}

	public SecureSecClusGrpTableObj( ISecureSchemaObj argSchema ) {
		schema = (IBusModelSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj>();
		allSecClusGrp = null;
		indexByClusterIdx = null;
		indexByNameIdx = null;
		indexByUNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return SecureSecClusGrpTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(SecureSecClusGrpTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public ISecureSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( ISecureSchemaObj value ) {
		schema = (IBusModelSchemaObj)value;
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
		allSecClusGrp = null;
		indexByClusterIdx = null;
		indexByNameIdx = null;
		indexByUNameIdx = null;
		List<ISecureSecClusGrpObj> toForget = new LinkedList<ISecureSecClusGrpObj>();
		ISecureSecClusGrpObj cur = null;
		Iterator<ISecureSecClusGrpObj> iter = members.values().iterator();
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
	 *	SecureSecClusGrpObj.
	 */
	@Override
	public ISecureSecClusGrpObj newInstance() {
		ISecureSecClusGrpObj inst = new SecureSecClusGrpObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	SecureSecClusGrpObj.
	 */
	@Override
	public ISecureSecClusGrpEditObj newEditInstance( ISecureSecClusGrpObj orig ) {
		ISecureSecClusGrpEditObj edit = new SecureSecClusGrpEditObj( orig );
		return( edit );
	}

	@Override
	public ISecureSecClusGrpObj constructByClassCode( int backingClassCode ) {
		ISecureSecClusGrpObj obj = null;
		if( backingClassCode == ISecureSecClusGrp.CLASS_CODE) {
			obj = ((ISecureSchemaObj)schema).getSecClusGrpTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public ISecureSecClusGrpObj realiseSecClusGrp( ISecureSecClusGrpObj Obj ) {
		ISecureSecClusGrpObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		ISecureSecClusGrpObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ISecureSecClusGrpObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByClusterIdx != null ) {
				ISecureSecClusGrpByClusterIdxKey keyClusterIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.remove( keepObj.getPKey() );
					if( mapClusterIdx.size() <= 0 ) {
						indexByClusterIdx.remove( keyClusterIdx );
					}
				}
			}

			if( indexByNameIdx != null ) {
				ISecureSecClusGrpByNameIdxKey keyNameIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj > mapNameIdx = indexByNameIdx.get( keyNameIdx );
				if( mapNameIdx != null ) {
					mapNameIdx.remove( keepObj.getPKey() );
					if( mapNameIdx.size() <= 0 ) {
						indexByNameIdx.remove( keyNameIdx );
					}
				}
			}

			if( indexByUNameIdx != null ) {
				ISecureSecClusGrpByUNameIdxKey keyUNameIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByUNameIdxKey();
				keyUNameIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.remove( keyUNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByClusterIdx != null ) {
				ISecureSecClusGrpByClusterIdxKey keyClusterIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				ISecureSecClusGrpByNameIdxKey keyNameIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj > mapNameIdx = indexByNameIdx.get( keyNameIdx );
				if( mapNameIdx != null ) {
					mapNameIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				ISecureSecClusGrpByUNameIdxKey keyUNameIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByUNameIdxKey();
				keyUNameIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( allSecClusGrp != null ) {
				allSecClusGrp.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSecClusGrp != null ) {
				allSecClusGrp.put( keepObj.getPKey(), keepObj );
			}

			if( indexByClusterIdx != null ) {
				ISecureSecClusGrpByClusterIdxKey keyClusterIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByClusterIdxKey();
				keyClusterIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj > mapClusterIdx = indexByClusterIdx.get( keyClusterIdx );
				if( mapClusterIdx != null ) {
					mapClusterIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				ISecureSecClusGrpByNameIdxKey keyNameIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj > mapNameIdx = indexByNameIdx.get( keyNameIdx );
				if( mapNameIdx != null ) {
					mapNameIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				ISecureSecClusGrpByUNameIdxKey keyUNameIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByUNameIdxKey();
				keyUNameIdx.setRequiredClusterId( keepObj.getRequiredClusterId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public ISecureSecClusGrpObj createSecClusGrp( ISecureSecClusGrpObj Obj ) {
		ISecureSecClusGrpObj obj = Obj;
		ISecureSecClusGrp rec = obj.getSecClusGrpRec();
		schema.getSecureBackingStore().getTableSecClusGrp().createSecClusGrp(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public ISecureSecClusGrpObj readSecClusGrp( $implCommaIJavaOptAtomType$ pkey ) {
		return( readSecClusGrp( pkey, false ) );
	}

	@Override
	public ISecureSecClusGrpObj readSecClusGrp( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		ISecureSecClusGrpObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			ISecureSecClusGrp readRec = schema.getSecureBackingStore().getTableSecClusGrp().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getSecClusGrpTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (ISecureSecClusGrpObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public ISecureSecClusGrpObj readCachedSecClusGrp( $implCommaIJavaOptAtomType$ pkey ) {
		ISecureSecClusGrpObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeSecClusGrp( ISecureSecClusGrpObj obj )
	{
		final String S_ProcName = "SecureSecClusGrpTableObj.reallyDeepDisposeSecClusGrp() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		ISecureSecClusGrpObj existing = readCachedSecClusGrp( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		ISecureSecClusGrpByClusterIdxKey keyClusterIdx = schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		ISecureSecClusGrpByNameIdxKey keyNameIdx = schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		ISecureSecClusGrpByUNameIdxKey keyUNameIdx = schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByUNameIdxKey();
		keyUNameIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );


					schema.getSecClusGrpMembTableObj().deepDisposeSecClusGrpMembByClusGrpIdx( existing.getRequiredSecClusGrpId() );

		if( indexByClusterIdx != null ) {
			if( indexByClusterIdx.containsKey( keyClusterIdx ) ) {
				indexByClusterIdx.get( keyClusterIdx ).remove( pkey );
				if( indexByClusterIdx.get( keyClusterIdx ).size() <= 0 ) {
					indexByClusterIdx.remove( keyClusterIdx );
				}
			}
		}

		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( keyNameIdx ) ) {
				indexByNameIdx.get( keyNameIdx ).remove( pkey );
				if( indexByNameIdx.get( keyNameIdx ).size() <= 0 ) {
					indexByNameIdx.remove( keyNameIdx );
				}
			}
		}

		if( indexByUNameIdx != null ) {
			indexByUNameIdx.remove( keyUNameIdx );
		}


	}
	@Override
	public void deepDisposeSecClusGrp( $implCommaIJavaOptAtomType$ pkey ) {
		ISecureSecClusGrpObj obj = readCachedSecClusGrp( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public ISecureSecClusGrpObj lockSecClusGrp( $implCommaIJavaOptAtomType$ pkey ) {
		ISecureSecClusGrpObj locked = null;
		ISecureSecClusGrp lockRec = schema.getSecureBackingStore().getTableSecClusGrp().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getSecClusGrpTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (ISecureSecClusGrpObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockSecClusGrp", pkey );
		}
		return( locked );
	}

	@Override
	public List<ISecureSecClusGrpObj> readAllSecClusGrp() {
		return( readAllSecClusGrp( false ) );
	}

	@Override
	public List<ISecureSecClusGrpObj> readAllSecClusGrp( boolean forceRead ) {
		final String S_ProcName = "readAllSecClusGrp";
		if( ( allSecClusGrp == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj> map = new HashMap<$implCommaIJavaOptAtomType$,ISecureSecClusGrpObj>();
			allSecClusGrp = map;
			ISecureSecClusGrp[] recList = schema.getSecureBackingStore().getTableSecClusGrp().readAllDerived( null );
			ISecureSecClusGrp rec;
			ISecureSecClusGrpObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureSecClusGrpObj realised = (ISecureSecClusGrpObj)obj.realise();
			}
		}
		int len = allSecClusGrp.size();
		ISecureSecClusGrpObj arr[] = new ISecureSecClusGrpObj[len];
		Iterator<ISecureSecClusGrpObj> valIter = allSecClusGrp.values().iterator();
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
		ArrayList<ISecureSecClusGrpObj> arrayList = new ArrayList<ISecureSecClusGrpObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureSecClusGrpObj> cmp = new Comparator<ISecureSecClusGrpObj>() {
			@Override
			public int compare( ISecureSecClusGrpObj lhs, ISecureSecClusGrpObj rhs ) {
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
		List<ISecureSecClusGrpObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<ISecureSecClusGrpObj> readCachedAllSecClusGrp() {
		final String S_ProcName = "readCachedAllSecClusGrp";
		ArrayList<ISecureSecClusGrpObj> arrayList = new ArrayList<ISecureSecClusGrpObj>();
		if( allSecClusGrp != null ) {
			int len = allSecClusGrp.size();
			ISecureSecClusGrpObj arr[] = new ISecureSecClusGrpObj[len];
			Iterator<ISecureSecClusGrpObj> valIter = allSecClusGrp.values().iterator();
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
		Comparator<ISecureSecClusGrpObj> cmp = new Comparator<ISecureSecClusGrpObj>() {
			public int compare( ISecureSecClusGrpObj lhs, ISecureSecClusGrpObj rhs ) {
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
	public ISecureSecClusGrpObj readSecClusGrpByIdIdx( ICFKeyHash256 SecClusGrpId )
	{
		return( readSecClusGrpByIdIdx( SecClusGrpId,
			false ) );
	}

	@Override
	public ISecureSecClusGrpObj readSecClusGrpByIdIdx( ICFKeyHash256 SecClusGrpId, boolean forceRead )
	{
		ISecureSecClusGrpObj obj = readSecClusGrp( SecClusGrpId, forceRead );
		return( obj );
	}

	@Override
	public List<ISecureSecClusGrpObj> readSecClusGrpByClusterIdx( ICFKeyHash256 ClusterId )
	{
		return( readSecClusGrpByClusterIdx( ClusterId,
			false ) );
	}

	@Override
	public List<ISecureSecClusGrpObj> readSecClusGrpByClusterIdx( ICFKeyHash256 ClusterId,
		boolean forceRead )
	{
		final String S_ProcName = "readSecClusGrpByClusterIdx";
		ISecureSecClusGrpByClusterIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj> dict;
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< ISecureSecClusGrpByClusterIdxKey,
				Map< $implCommaIJavaOptAtomType$, ISecureSecClusGrpObj > >();
		}
		if( ( ! forceRead ) && indexByClusterIdx.containsKey( key ) ) {
			dict = indexByClusterIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj>();
			ISecureSecClusGrpObj obj;
			ISecureSecClusGrp[] recList = schema.getSecureBackingStore().getTableSecClusGrp().readDerivedByClusterIdx( null,
				ClusterId );
			ISecureSecClusGrp rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecClusGrpTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureSecClusGrpObj realised = (ISecureSecClusGrpObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByClusterIdx.put( key, dict );
		}
		int len = dict.size();
		ISecureSecClusGrpObj arr[] = new ISecureSecClusGrpObj[len];
		Iterator<ISecureSecClusGrpObj> valIter = dict.values().iterator();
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
		ArrayList<ISecureSecClusGrpObj> arrayList = new ArrayList<ISecureSecClusGrpObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureSecClusGrpObj> cmp = new Comparator<ISecureSecClusGrpObj>() {
			@Override
			public int compare( ISecureSecClusGrpObj lhs, ISecureSecClusGrpObj rhs ) {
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
		List<ISecureSecClusGrpObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<ISecureSecClusGrpObj> readSecClusGrpByNameIdx( String Name )
	{
		return( readSecClusGrpByNameIdx( Name,
			false ) );
	}

	@Override
	public List<ISecureSecClusGrpObj> readSecClusGrpByNameIdx( String Name,
		boolean forceRead )
	{
		final String S_ProcName = "readSecClusGrpByNameIdx";
		ISecureSecClusGrpByNameIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByNameIdxKey();
		key.setRequiredName( Name );
		Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj> dict;
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< ISecureSecClusGrpByNameIdxKey,
				Map< $implCommaIJavaOptAtomType$, ISecureSecClusGrpObj > >();
		}
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			dict = indexByNameIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj>();
			ISecureSecClusGrpObj obj;
			ISecureSecClusGrp[] recList = schema.getSecureBackingStore().getTableSecClusGrp().readDerivedByNameIdx( null,
				Name );
			ISecureSecClusGrp rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSecClusGrpTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureSecClusGrpObj realised = (ISecureSecClusGrpObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByNameIdx.put( key, dict );
		}
		int len = dict.size();
		ISecureSecClusGrpObj arr[] = new ISecureSecClusGrpObj[len];
		Iterator<ISecureSecClusGrpObj> valIter = dict.values().iterator();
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
		ArrayList<ISecureSecClusGrpObj> arrayList = new ArrayList<ISecureSecClusGrpObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureSecClusGrpObj> cmp = new Comparator<ISecureSecClusGrpObj>() {
			@Override
			public int compare( ISecureSecClusGrpObj lhs, ISecureSecClusGrpObj rhs ) {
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
		List<ISecureSecClusGrpObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public ISecureSecClusGrpObj readSecClusGrpByUNameIdx( ICFKeyHash256 ClusterId,
		String Name )
	{
		return( readSecClusGrpByUNameIdx( ClusterId,
			Name,
			false ) );
	}

	@Override
	public ISecureSecClusGrpObj readSecClusGrpByUNameIdx( ICFKeyHash256 ClusterId,
		String Name, boolean forceRead )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< ISecureSecClusGrpByUNameIdxKey,
				ISecureSecClusGrpObj >();
		}
		ISecureSecClusGrpByUNameIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByUNameIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredName( Name );
		ISecureSecClusGrpObj obj = null;
		if( ( ! forceRead ) && indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
		}
		else {
			ISecureSecClusGrp rec = schema.getSecureBackingStore().getTableSecClusGrp().readDerivedByUNameIdx( null,
				ClusterId,
				Name );
			if( rec != null ) {
				obj = schema.getSecClusGrpTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (ISecureSecClusGrpObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public ISecureSecClusGrpObj readCachedSecClusGrpByIdIdx( ICFKeyHash256 SecClusGrpId )
	{
		ISecureSecClusGrpObj obj = null;
		obj = readCachedSecClusGrp( SecClusGrpId );
		return( obj );
	}

	@Override
	public List<ISecureSecClusGrpObj> readCachedSecClusGrpByClusterIdx( ICFKeyHash256 ClusterId )
	{
		final String S_ProcName = "readCachedSecClusGrpByClusterIdx";
		ISecureSecClusGrpByClusterIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		ArrayList<ISecureSecClusGrpObj> arrayList = new ArrayList<ISecureSecClusGrpObj>();
		if( indexByClusterIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj> dict;
			if( indexByClusterIdx.containsKey( key ) ) {
				dict = indexByClusterIdx.get( key );
				int len = dict.size();
				ISecureSecClusGrpObj arr[] = new ISecureSecClusGrpObj[len];
				Iterator<ISecureSecClusGrpObj> valIter = dict.values().iterator();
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
			ISecureSecClusGrpObj obj;
			Iterator<ISecureSecClusGrpObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ISecureSecClusGrpObj> cmp = new Comparator<ISecureSecClusGrpObj>() {
			@Override
			public int compare( ISecureSecClusGrpObj lhs, ISecureSecClusGrpObj rhs ) {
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
	public List<ISecureSecClusGrpObj> readCachedSecClusGrpByNameIdx( String Name )
	{
		final String S_ProcName = "readCachedSecClusGrpByNameIdx";
		ISecureSecClusGrpByNameIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByNameIdxKey();
		key.setRequiredName( Name );
		ArrayList<ISecureSecClusGrpObj> arrayList = new ArrayList<ISecureSecClusGrpObj>();
		if( indexByNameIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj> dict;
			if( indexByNameIdx.containsKey( key ) ) {
				dict = indexByNameIdx.get( key );
				int len = dict.size();
				ISecureSecClusGrpObj arr[] = new ISecureSecClusGrpObj[len];
				Iterator<ISecureSecClusGrpObj> valIter = dict.values().iterator();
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
			ISecureSecClusGrpObj obj;
			Iterator<ISecureSecClusGrpObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ISecureSecClusGrpObj> cmp = new Comparator<ISecureSecClusGrpObj>() {
			@Override
			public int compare( ISecureSecClusGrpObj lhs, ISecureSecClusGrpObj rhs ) {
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
	public ISecureSecClusGrpObj readCachedSecClusGrpByUNameIdx( ICFKeyHash256 ClusterId,
		String Name )
	{
		ISecureSecClusGrpObj obj = null;
		ISecureSecClusGrpByUNameIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByUNameIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredName( Name );
		if( indexByUNameIdx != null ) {
			if( indexByUNameIdx.containsKey( key ) ) {
				obj = indexByUNameIdx.get( key );
			}
			else {
				Iterator<ISecureSecClusGrpObj> valIter = members.values().iterator();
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
			Iterator<ISecureSecClusGrpObj> valIter = members.values().iterator();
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
	public void deepDisposeSecClusGrpByIdIdx( ICFKeyHash256 SecClusGrpId )
	{
		ISecureSecClusGrpObj obj = readCachedSecClusGrpByIdIdx( SecClusGrpId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeSecClusGrpByClusterIdx( ICFKeyHash256 ClusterId )
	{
		final String S_ProcName = "deepDisposeSecClusGrpByClusterIdx";
		ISecureSecClusGrpObj obj;
		List<ISecureSecClusGrpObj> arrayList = readCachedSecClusGrpByClusterIdx( ClusterId );
		if( arrayList != null )  {
			Iterator<ISecureSecClusGrpObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecClusGrpByNameIdx( String Name )
	{
		final String S_ProcName = "deepDisposeSecClusGrpByNameIdx";
		ISecureSecClusGrpObj obj;
		List<ISecureSecClusGrpObj> arrayList = readCachedSecClusGrpByNameIdx( Name );
		if( arrayList != null )  {
			Iterator<ISecureSecClusGrpObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSecClusGrpByUNameIdx( ICFKeyHash256 ClusterId,
		String Name )
	{
		ISecureSecClusGrpObj obj = readCachedSecClusGrpByUNameIdx( ClusterId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public ISecureSecClusGrpObj updateSecClusGrp( ISecureSecClusGrpObj Obj ) {
		ISecureSecClusGrpObj obj = Obj;
		schema.getSecureBackingStore().getTableSecClusGrp().updateSecClusGrp( null,
			Obj.getSecClusGrpRec() );
		obj = (ISecureSecClusGrpObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteSecClusGrp( ISecureSecClusGrpObj Obj ) {
		ISecureSecClusGrpObj obj = Obj;
		schema.getSecureBackingStore().getTableSecClusGrp().deleteSecClusGrp( null,
			obj.getSecClusGrpRec() );
		Obj.forget();
	}

	@Override
	public void deleteSecClusGrpByIdIdx( ICFKeyHash256 SecClusGrpId )
	{
		ISecureSecClusGrpObj obj = readSecClusGrp(SecClusGrpId);
		if( obj != null ) {
			ISecureSecClusGrpEditObj editObj = (ISecureSecClusGrpEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ISecureSecClusGrpEditObj)obj.beginEdit();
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
		deepDisposeSecClusGrpByIdIdx( SecClusGrpId );
	}

	@Override
	public void deleteSecClusGrpByClusterIdx( ICFKeyHash256 ClusterId )
	{
		ISecureSecClusGrpByClusterIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByClusterIdxKey();
		key.setRequiredClusterId( ClusterId );
		if( indexByClusterIdx == null ) {
			indexByClusterIdx = new HashMap< ISecureSecClusGrpByClusterIdxKey,
				Map< $implCommaIJavaOptAtomType$, ISecureSecClusGrpObj > >();
		}
		if( indexByClusterIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj> dict = indexByClusterIdx.get( key );
			schema.getSecureBackingStore().getTableSecClusGrp().deleteSecClusGrpByClusterIdx( null,
				ClusterId );
			Iterator<ISecureSecClusGrpObj> iter = dict.values().iterator();
			ISecureSecClusGrpObj obj;
			List<ISecureSecClusGrpObj> toForget = new LinkedList<ISecureSecClusGrpObj>();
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
			schema.getSecureBackingStore().getTableSecClusGrp().deleteSecClusGrpByClusterIdx( null,
				ClusterId );
		}
		deepDisposeSecClusGrpByClusterIdx( ClusterId );
	}

	@Override
	public void deleteSecClusGrpByNameIdx( String Name )
	{
		ISecureSecClusGrpByNameIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByNameIdxKey();
		key.setRequiredName( Name );
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< ISecureSecClusGrpByNameIdxKey,
				Map< $implCommaIJavaOptAtomType$, ISecureSecClusGrpObj > >();
		}
		if( indexByNameIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, ISecureSecClusGrpObj> dict = indexByNameIdx.get( key );
			schema.getSecureBackingStore().getTableSecClusGrp().deleteSecClusGrpByNameIdx( null,
				Name );
			Iterator<ISecureSecClusGrpObj> iter = dict.values().iterator();
			ISecureSecClusGrpObj obj;
			List<ISecureSecClusGrpObj> toForget = new LinkedList<ISecureSecClusGrpObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByNameIdx.remove( key );
		}
		else {
			schema.getSecureBackingStore().getTableSecClusGrp().deleteSecClusGrpByNameIdx( null,
				Name );
		}
		deepDisposeSecClusGrpByNameIdx( Name );
	}

	@Override
	public void deleteSecClusGrpByUNameIdx( ICFKeyHash256 ClusterId,
		String Name )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< ISecureSecClusGrpByUNameIdxKey,
				ISecureSecClusGrpObj >();
		}
		ISecureSecClusGrpByUNameIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecClusGrp().newByUNameIdxKey();
		key.setRequiredClusterId( ClusterId );
		key.setRequiredName( Name );
		ISecureSecClusGrpObj obj = null;
		if( indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
			schema.getSecureBackingStore().getTableSecClusGrp().deleteSecClusGrpByUNameIdx( null,
				ClusterId,
				Name );
			obj.forget();
		}
		else {
			schema.getSecureBackingStore().getTableSecClusGrp().deleteSecClusGrpByUNameIdx( null,
				ClusterId,
				Name );
		}
		deepDisposeSecClusGrpByUNameIdx( ClusterId,
				Name );
	}
}