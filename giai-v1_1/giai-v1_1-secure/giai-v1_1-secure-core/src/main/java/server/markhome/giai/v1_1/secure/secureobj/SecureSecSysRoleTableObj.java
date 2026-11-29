// Description: Java 25 Table Object implementation for SecSysRole.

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

public class SecureSecSysRoleTableObj
	implements ISecureSecSysRoleTableObj
{
	protected IBusModelSchemaObj schema;
	protected static int runtimeClassCode = ISecureSecSysRole.CLASS_CODE;
	protected static final int backingClassCode = ISecureSecSysRole.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, ISecureSecSysRoleObj> members;
	private Map<$implCommaIJavaOptAtomType$, ISecureSecSysRoleObj> allSecSysRole;
	private Map< ISecureSecSysRoleByUNameIdxKey,
		ISecureSecSysRoleObj > indexByUNameIdx;
	public static String TABLE_NAME = "SecSysRole";
	public static String TABLE_DBNAME = "secsysrole";

	public SecureSecSysRoleTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, ISecureSecSysRoleObj>();
		allSecSysRole = null;
		indexByUNameIdx = null;
	}

	public SecureSecSysRoleTableObj( ISecureSchemaObj argSchema ) {
		schema = (IBusModelSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, ISecureSecSysRoleObj>();
		allSecSysRole = null;
		indexByUNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return SecureSecSysRoleTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(SecureSecSysRoleTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allSecSysRole = null;
		indexByUNameIdx = null;
		List<ISecureSecSysRoleObj> toForget = new LinkedList<ISecureSecSysRoleObj>();
		ISecureSecSysRoleObj cur = null;
		Iterator<ISecureSecSysRoleObj> iter = members.values().iterator();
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
	 *	SecureSecSysRoleObj.
	 */
	@Override
	public ISecureSecSysRoleObj newInstance() {
		ISecureSecSysRoleObj inst = new SecureSecSysRoleObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	SecureSecSysRoleObj.
	 */
	@Override
	public ISecureSecSysRoleEditObj newEditInstance( ISecureSecSysRoleObj orig ) {
		ISecureSecSysRoleEditObj edit = new SecureSecSysRoleEditObj( orig );
		return( edit );
	}

	@Override
	public ISecureSecSysRoleObj constructByClassCode( int backingClassCode ) {
		ISecureSecSysRoleObj obj = null;
		if( backingClassCode == ISecureSecSysRole.CLASS_CODE) {
			obj = ((ISecureSchemaObj)schema).getSecSysRoleTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public ISecureSecSysRoleObj realiseSecSysRole( ISecureSecSysRoleObj Obj ) {
		ISecureSecSysRoleObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		ISecureSecSysRoleObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ISecureSecSysRoleObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByUNameIdx != null ) {
				ISecureSecSysRoleByUNameIdxKey keyUNameIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRole().newByUNameIdxKey();
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.remove( keyUNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByUNameIdx != null ) {
				ISecureSecSysRoleByUNameIdxKey keyUNameIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRole().newByUNameIdxKey();
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( allSecSysRole != null ) {
				allSecSysRole.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSecSysRole != null ) {
				allSecSysRole.put( keepObj.getPKey(), keepObj );
			}

			if( indexByUNameIdx != null ) {
				ISecureSecSysRoleByUNameIdxKey keyUNameIdx =
					schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRole().newByUNameIdxKey();
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public ISecureSecSysRoleObj createSecSysRole( ISecureSecSysRoleObj Obj ) {
		ISecureSecSysRoleObj obj = Obj;
		ISecureSecSysRole rec = obj.getSecSysRoleRec();
		schema.getSecureBackingStore().getTableSecSysRole().createSecSysRole(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public ISecureSecSysRoleObj readSecSysRole( $implCommaIJavaOptAtomType$ pkey ) {
		return( readSecSysRole( pkey, false ) );
	}

	@Override
	public ISecureSecSysRoleObj readSecSysRole( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		ISecureSecSysRoleObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			ISecureSecSysRole readRec = schema.getSecureBackingStore().getTableSecSysRole().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getSecSysRoleTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (ISecureSecSysRoleObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public ISecureSecSysRoleObj readCachedSecSysRole( $implCommaIJavaOptAtomType$ pkey ) {
		ISecureSecSysRoleObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeSecSysRole( ISecureSecSysRoleObj obj )
	{
		final String S_ProcName = "SecureSecSysRoleTableObj.reallyDeepDisposeSecSysRole() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		ISecureSecSysRoleObj existing = readCachedSecSysRole( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		ISecureSecSysRoleByUNameIdxKey keyUNameIdx = schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRole().newByUNameIdxKey();
		keyUNameIdx.setRequiredName( existing.getRequiredName() );


					schema.getSecSysRoleMembTableObj().deepDisposeSecSysRoleMembBySysRoleIdx( existing.getRequiredSecSysRoleId() );
					schema.getSecSysRoleEnablesTableObj().deepDisposeSecSysRoleEnablesBySysRoleIdx( existing.getRequiredSecSysRoleId() );

		if( indexByUNameIdx != null ) {
			indexByUNameIdx.remove( keyUNameIdx );
		}


	}
	@Override
	public void deepDisposeSecSysRole( $implCommaIJavaOptAtomType$ pkey ) {
		ISecureSecSysRoleObj obj = readCachedSecSysRole( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public ISecureSecSysRoleObj lockSecSysRole( $implCommaIJavaOptAtomType$ pkey ) {
		ISecureSecSysRoleObj locked = null;
		ISecureSecSysRole lockRec = schema.getSecureBackingStore().getTableSecSysRole().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getSecSysRoleTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (ISecureSecSysRoleObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockSecSysRole", pkey );
		}
		return( locked );
	}

	@Override
	public List<ISecureSecSysRoleObj> readAllSecSysRole() {
		return( readAllSecSysRole( false ) );
	}

	@Override
	public List<ISecureSecSysRoleObj> readAllSecSysRole( boolean forceRead ) {
		final String S_ProcName = "readAllSecSysRole";
		if( ( allSecSysRole == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, ISecureSecSysRoleObj> map = new HashMap<$implCommaIJavaOptAtomType$,ISecureSecSysRoleObj>();
			allSecSysRole = map;
			ISecureSecSysRole[] recList = schema.getSecureBackingStore().getTableSecSysRole().readAllDerived( null );
			ISecureSecSysRole rec;
			ISecureSecSysRoleObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				ISecureSecSysRoleObj realised = (ISecureSecSysRoleObj)obj.realise();
			}
		}
		int len = allSecSysRole.size();
		ISecureSecSysRoleObj arr[] = new ISecureSecSysRoleObj[len];
		Iterator<ISecureSecSysRoleObj> valIter = allSecSysRole.values().iterator();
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
		ArrayList<ISecureSecSysRoleObj> arrayList = new ArrayList<ISecureSecSysRoleObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ISecureSecSysRoleObj> cmp = new Comparator<ISecureSecSysRoleObj>() {
			@Override
			public int compare( ISecureSecSysRoleObj lhs, ISecureSecSysRoleObj rhs ) {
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
		List<ISecureSecSysRoleObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<ISecureSecSysRoleObj> readCachedAllSecSysRole() {
		final String S_ProcName = "readCachedAllSecSysRole";
		ArrayList<ISecureSecSysRoleObj> arrayList = new ArrayList<ISecureSecSysRoleObj>();
		if( allSecSysRole != null ) {
			int len = allSecSysRole.size();
			ISecureSecSysRoleObj arr[] = new ISecureSecSysRoleObj[len];
			Iterator<ISecureSecSysRoleObj> valIter = allSecSysRole.values().iterator();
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
		Comparator<ISecureSecSysRoleObj> cmp = new Comparator<ISecureSecSysRoleObj>() {
			public int compare( ISecureSecSysRoleObj lhs, ISecureSecSysRoleObj rhs ) {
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
	public ISecureSecSysRoleObj readSecSysRoleByIdIdx( ICFKeyHash256 SecSysRoleId )
	{
		return( readSecSysRoleByIdIdx( SecSysRoleId,
			false ) );
	}

	@Override
	public ISecureSecSysRoleObj readSecSysRoleByIdIdx( ICFKeyHash256 SecSysRoleId, boolean forceRead )
	{
		ISecureSecSysRoleObj obj = readSecSysRole( SecSysRoleId, forceRead );
		return( obj );
	}

	@Override
	public ISecureSecSysRoleObj readSecSysRoleByUNameIdx( String Name )
	{
		return( readSecSysRoleByUNameIdx( Name,
			false ) );
	}

	@Override
	public ISecureSecSysRoleObj readSecSysRoleByUNameIdx( String Name, boolean forceRead )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< ISecureSecSysRoleByUNameIdxKey,
				ISecureSecSysRoleObj >();
		}
		ISecureSecSysRoleByUNameIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRole().newByUNameIdxKey();
		key.setRequiredName( Name );
		ISecureSecSysRoleObj obj = null;
		if( ( ! forceRead ) && indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
		}
		else {
			ISecureSecSysRole rec = schema.getSecureBackingStore().getTableSecSysRole().readDerivedByUNameIdx( null,
				Name );
			if( rec != null ) {
				obj = schema.getSecSysRoleTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (ISecureSecSysRoleObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public ISecureSecSysRoleObj readCachedSecSysRoleByIdIdx( ICFKeyHash256 SecSysRoleId )
	{
		ISecureSecSysRoleObj obj = null;
		obj = readCachedSecSysRole( SecSysRoleId );
		return( obj );
	}

	@Override
	public ISecureSecSysRoleObj readCachedSecSysRoleByUNameIdx( String Name )
	{
		ISecureSecSysRoleObj obj = null;
		ISecureSecSysRoleByUNameIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRole().newByUNameIdxKey();
		key.setRequiredName( Name );
		if( indexByUNameIdx != null ) {
			if( indexByUNameIdx.containsKey( key ) ) {
				obj = indexByUNameIdx.get( key );
			}
			else {
				Iterator<ISecureSecSysRoleObj> valIter = members.values().iterator();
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
			Iterator<ISecureSecSysRoleObj> valIter = members.values().iterator();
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
	public void deepDisposeSecSysRoleByIdIdx( ICFKeyHash256 SecSysRoleId )
	{
		ISecureSecSysRoleObj obj = readCachedSecSysRoleByIdIdx( SecSysRoleId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeSecSysRoleByUNameIdx( String Name )
	{
		ISecureSecSysRoleObj obj = readCachedSecSysRoleByUNameIdx( Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public ISecureSecSysRoleObj updateSecSysRole( ISecureSecSysRoleObj Obj ) {
		ISecureSecSysRoleObj obj = Obj;
		schema.getSecureBackingStore().getTableSecSysRole().updateSecSysRole( null,
			Obj.getSecSysRoleRec() );
		obj = (ISecureSecSysRoleObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteSecSysRole( ISecureSecSysRoleObj Obj ) {
		ISecureSecSysRoleObj obj = Obj;
		schema.getSecureBackingStore().getTableSecSysRole().deleteSecSysRole( null,
			obj.getSecSysRoleRec() );
		Obj.forget();
	}

	@Override
	public void deleteSecSysRoleByIdIdx( ICFKeyHash256 SecSysRoleId )
	{
		ISecureSecSysRoleObj obj = readSecSysRole(SecSysRoleId);
		if( obj != null ) {
			ISecureSecSysRoleEditObj editObj = (ISecureSecSysRoleEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ISecureSecSysRoleEditObj)obj.beginEdit();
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
		deepDisposeSecSysRoleByIdIdx( SecSysRoleId );
	}

	@Override
	public void deleteSecSysRoleByUNameIdx( String Name )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< ISecureSecSysRoleByUNameIdxKey,
				ISecureSecSysRoleObj >();
		}
		ISecureSecSysRoleByUNameIdxKey key = schema.getSecureBackingStore().getSecureFactory().getFactorySecSysRole().newByUNameIdxKey();
		key.setRequiredName( Name );
		ISecureSecSysRoleObj obj = null;
		if( indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
			schema.getSecureBackingStore().getTableSecSysRole().deleteSecSysRoleByUNameIdx( null,
				Name );
			obj.forget();
		}
		else {
			schema.getSecureBackingStore().getTableSecSysRole().deleteSecSysRoleByUNameIdx( null,
				Name );
		}
		deepDisposeSecSysRoleByUNameIdx( Name );
	}
}