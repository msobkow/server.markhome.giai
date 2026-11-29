// Description: Java 25 Table Object implementation for MimeType.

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

package server.markhome.giai.v1_1.internet.internetobj;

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
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;

public class InterNetMimeTypeTableObj
	implements IInterNetMimeTypeTableObj
{
	protected IBusModelSchemaObj schema;
	protected static int runtimeClassCode = IInterNetMimeType.CLASS_CODE;
	protected static final int backingClassCode = IInterNetMimeType.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IInterNetMimeTypeObj> members;
	private Map<$implCommaIJavaOptAtomType$, IInterNetMimeTypeObj> allMimeType;
	private Map< IInterNetMimeTypeByUNameIdxKey,
		IInterNetMimeTypeObj > indexByUNameIdx;
	public static String TABLE_NAME = "MimeType";
	public static String TABLE_DBNAME = "mimetype";

	public InterNetMimeTypeTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetMimeTypeObj>();
		allMimeType = null;
		indexByUNameIdx = null;
	}

	public InterNetMimeTypeTableObj( IInterNetSchemaObj argSchema ) {
		schema = (IBusModelSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetMimeTypeObj>();
		allMimeType = null;
		indexByUNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return InterNetMimeTypeTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(InterNetMimeTypeTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public IInterNetSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IInterNetSchemaObj value ) {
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
		allMimeType = null;
		indexByUNameIdx = null;
		List<IInterNetMimeTypeObj> toForget = new LinkedList<IInterNetMimeTypeObj>();
		IInterNetMimeTypeObj cur = null;
		Iterator<IInterNetMimeTypeObj> iter = members.values().iterator();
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
	 *	InterNetMimeTypeObj.
	 */
	@Override
	public IInterNetMimeTypeObj newInstance() {
		IInterNetMimeTypeObj inst = new InterNetMimeTypeObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	InterNetMimeTypeObj.
	 */
	@Override
	public IInterNetMimeTypeEditObj newEditInstance( IInterNetMimeTypeObj orig ) {
		IInterNetMimeTypeEditObj edit = new InterNetMimeTypeEditObj( orig );
		return( edit );
	}

	@Override
	public IInterNetMimeTypeObj constructByClassCode( int backingClassCode ) {
		IInterNetMimeTypeObj obj = null;
		if( backingClassCode == IInterNetMimeType.CLASS_CODE) {
			obj = ((IInterNetSchemaObj)schema).getMimeTypeTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IInterNetMimeTypeObj realiseMimeType( IInterNetMimeTypeObj Obj ) {
		IInterNetMimeTypeObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetMimeTypeObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IInterNetMimeTypeObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByUNameIdx != null ) {
				IInterNetMimeTypeByUNameIdxKey keyUNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMimeType().newByUNameIdxKey();
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.remove( keyUNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByUNameIdx != null ) {
				IInterNetMimeTypeByUNameIdxKey keyUNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMimeType().newByUNameIdxKey();
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( allMimeType != null ) {
				allMimeType.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allMimeType != null ) {
				allMimeType.put( keepObj.getPKey(), keepObj );
			}

			if( indexByUNameIdx != null ) {
				IInterNetMimeTypeByUNameIdxKey keyUNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMimeType().newByUNameIdxKey();
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IInterNetMimeTypeObj createMimeType( IInterNetMimeTypeObj Obj ) {
		IInterNetMimeTypeObj obj = Obj;
		IInterNetMimeType rec = obj.getMimeTypeRec();
		schema.getInterNetBackingStore().getTableMimeType().createMimeType(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IInterNetMimeTypeObj readMimeType( $implCommaIJavaOptAtomType$ pkey ) {
		return( readMimeType( pkey, false ) );
	}

	@Override
	public IInterNetMimeTypeObj readMimeType( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IInterNetMimeTypeObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IInterNetMimeType readRec = schema.getInterNetBackingStore().getTableMimeType().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getMimeTypeTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IInterNetMimeTypeObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetMimeTypeObj readCachedMimeType( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetMimeTypeObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeMimeType( IInterNetMimeTypeObj obj )
	{
		final String S_ProcName = "InterNetMimeTypeTableObj.reallyDeepDisposeMimeType() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetMimeTypeObj existing = readCachedMimeType( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IInterNetMimeTypeByUNameIdxKey keyUNameIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMimeType().newByUNameIdxKey();
		keyUNameIdx.setRequiredName( existing.getRequiredName() );



		if( indexByUNameIdx != null ) {
			indexByUNameIdx.remove( keyUNameIdx );
		}


	}
	@Override
	public void deepDisposeMimeType( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetMimeTypeObj obj = readCachedMimeType( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetMimeTypeObj lockMimeType( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetMimeTypeObj locked = null;
		IInterNetMimeType lockRec = schema.getInterNetBackingStore().getTableMimeType().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getMimeTypeTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IInterNetMimeTypeObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockMimeType", pkey );
		}
		return( locked );
	}

	@Override
	public List<IInterNetMimeTypeObj> readAllMimeType() {
		return( readAllMimeType( false ) );
	}

	@Override
	public List<IInterNetMimeTypeObj> readAllMimeType( boolean forceRead ) {
		final String S_ProcName = "readAllMimeType";
		if( ( allMimeType == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetMimeTypeObj> map = new HashMap<$implCommaIJavaOptAtomType$,IInterNetMimeTypeObj>();
			allMimeType = map;
			IInterNetMimeType[] recList = schema.getInterNetBackingStore().getTableMimeType().readAllDerived( null );
			IInterNetMimeType rec;
			IInterNetMimeTypeObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetMimeTypeObj realised = (IInterNetMimeTypeObj)obj.realise();
			}
		}
		int len = allMimeType.size();
		IInterNetMimeTypeObj arr[] = new IInterNetMimeTypeObj[len];
		Iterator<IInterNetMimeTypeObj> valIter = allMimeType.values().iterator();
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
		ArrayList<IInterNetMimeTypeObj> arrayList = new ArrayList<IInterNetMimeTypeObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetMimeTypeObj> cmp = new Comparator<IInterNetMimeTypeObj>() {
			@Override
			public int compare( IInterNetMimeTypeObj lhs, IInterNetMimeTypeObj rhs ) {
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
		List<IInterNetMimeTypeObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetMimeTypeObj> readCachedAllMimeType() {
		final String S_ProcName = "readCachedAllMimeType";
		ArrayList<IInterNetMimeTypeObj> arrayList = new ArrayList<IInterNetMimeTypeObj>();
		if( allMimeType != null ) {
			int len = allMimeType.size();
			IInterNetMimeTypeObj arr[] = new IInterNetMimeTypeObj[len];
			Iterator<IInterNetMimeTypeObj> valIter = allMimeType.values().iterator();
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
		Comparator<IInterNetMimeTypeObj> cmp = new Comparator<IInterNetMimeTypeObj>() {
			public int compare( IInterNetMimeTypeObj lhs, IInterNetMimeTypeObj rhs ) {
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
	public IInterNetMimeTypeObj readMimeTypeByIdIdx( int MimeTypeId )
	{
		return( readMimeTypeByIdIdx( MimeTypeId,
			false ) );
	}

	@Override
	public IInterNetMimeTypeObj readMimeTypeByIdIdx( int MimeTypeId, boolean forceRead )
	{
		IInterNetMimeTypeObj obj = readMimeType( MimeTypeId, forceRead );
		return( obj );
	}

	@Override
	public IInterNetMimeTypeObj readMimeTypeByUNameIdx( String Name )
	{
		return( readMimeTypeByUNameIdx( Name,
			false ) );
	}

	@Override
	public IInterNetMimeTypeObj readMimeTypeByUNameIdx( String Name, boolean forceRead )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< IInterNetMimeTypeByUNameIdxKey,
				IInterNetMimeTypeObj >();
		}
		IInterNetMimeTypeByUNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMimeType().newByUNameIdxKey();
		key.setRequiredName( Name );
		IInterNetMimeTypeObj obj = null;
		if( ( ! forceRead ) && indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
		}
		else {
			IInterNetMimeType rec = schema.getInterNetBackingStore().getTableMimeType().readDerivedByUNameIdx( null,
				Name );
			if( rec != null ) {
				obj = schema.getMimeTypeTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IInterNetMimeTypeObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetMimeTypeObj readCachedMimeTypeByIdIdx( int MimeTypeId )
	{
		IInterNetMimeTypeObj obj = null;
		obj = readCachedMimeType( MimeTypeId );
		return( obj );
	}

	@Override
	public IInterNetMimeTypeObj readCachedMimeTypeByUNameIdx( String Name )
	{
		IInterNetMimeTypeObj obj = null;
		IInterNetMimeTypeByUNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMimeType().newByUNameIdxKey();
		key.setRequiredName( Name );
		if( indexByUNameIdx != null ) {
			if( indexByUNameIdx.containsKey( key ) ) {
				obj = indexByUNameIdx.get( key );
			}
			else {
				Iterator<IInterNetMimeTypeObj> valIter = members.values().iterator();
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
			Iterator<IInterNetMimeTypeObj> valIter = members.values().iterator();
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
	public void deepDisposeMimeTypeByIdIdx( int MimeTypeId )
	{
		IInterNetMimeTypeObj obj = readCachedMimeTypeByIdIdx( MimeTypeId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeMimeTypeByUNameIdx( String Name )
	{
		IInterNetMimeTypeObj obj = readCachedMimeTypeByUNameIdx( Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetMimeTypeObj updateMimeType( IInterNetMimeTypeObj Obj ) {
		IInterNetMimeTypeObj obj = Obj;
		schema.getInterNetBackingStore().getTableMimeType().updateMimeType( null,
			Obj.getMimeTypeRec() );
		obj = (IInterNetMimeTypeObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteMimeType( IInterNetMimeTypeObj Obj ) {
		IInterNetMimeTypeObj obj = Obj;
		schema.getInterNetBackingStore().getTableMimeType().deleteMimeType( null,
			obj.getMimeTypeRec() );
		Obj.forget();
	}

	@Override
	public void deleteMimeTypeByIdIdx( int MimeTypeId )
	{
		IInterNetMimeTypeObj obj = readMimeType(MimeTypeId);
		if( obj != null ) {
			IInterNetMimeTypeEditObj editObj = (IInterNetMimeTypeEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IInterNetMimeTypeEditObj)obj.beginEdit();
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
		deepDisposeMimeTypeByIdIdx( MimeTypeId );
	}

	@Override
	public void deleteMimeTypeByUNameIdx( String Name )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< IInterNetMimeTypeByUNameIdxKey,
				IInterNetMimeTypeObj >();
		}
		IInterNetMimeTypeByUNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMimeType().newByUNameIdxKey();
		key.setRequiredName( Name );
		IInterNetMimeTypeObj obj = null;
		if( indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
			schema.getInterNetBackingStore().getTableMimeType().deleteMimeTypeByUNameIdx( null,
				Name );
			obj.forget();
		}
		else {
			schema.getInterNetBackingStore().getTableMimeType().deleteMimeTypeByUNameIdx( null,
				Name );
		}
		deepDisposeMimeTypeByUNameIdx( Name );
	}
}