// Description: Java 25 Table Object implementation for DefClass.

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

public class GiKbDefClassTableObj
	implements IGiKbDefClassTableObj
{
	protected IGiKbSchemaObj schema;
	protected static int runtimeClassCode = IGiKbDefClass.CLASS_CODE;
	protected static final int backingClassCode = IGiKbDefClass.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IGiKbDefClassObj> members;
	private Map<$implCommaIJavaOptAtomType$, IGiKbDefClassObj> allDefClass;
	private Map< IGiKbDefClassByNameIdxKey,
		IGiKbDefClassObj > indexByNameIdx;
	private Map< IGiKbDefClassByBaseIdxKey,
		Map<$implCommaIJavaOptAtomType$, IGiKbDefClassObj > > indexByBaseIdx;
	public static String TABLE_NAME = "DefClass";
	public static String TABLE_DBNAME = "kbdefclass";

	public GiKbDefClassTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IGiKbDefClassObj>();
		allDefClass = null;
		indexByNameIdx = null;
		indexByBaseIdx = null;
	}

	public GiKbDefClassTableObj( IGiKbSchemaObj argSchema ) {
		schema = (IGiKbSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IGiKbDefClassObj>();
		allDefClass = null;
		indexByNameIdx = null;
		indexByBaseIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return GiKbDefClassTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(GiKbDefClassTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allDefClass = null;
		indexByNameIdx = null;
		indexByBaseIdx = null;
		List<IGiKbDefClassObj> toForget = new LinkedList<IGiKbDefClassObj>();
		IGiKbDefClassObj cur = null;
		Iterator<IGiKbDefClassObj> iter = members.values().iterator();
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
	 *	GiKbDefClassObj.
	 */
	@Override
	public IGiKbDefClassObj newInstance() {
		IGiKbDefClassObj inst = new GiKbDefClassObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	GiKbDefClassObj.
	 */
	@Override
	public IGiKbDefClassEditObj newEditInstance( IGiKbDefClassObj orig ) {
		IGiKbDefClassEditObj edit = new GiKbDefClassEditObj( orig );
		return( edit );
	}

	@Override
	public IGiKbDefClassObj constructByClassCode( int backingClassCode ) {
		IGiKbDefClassObj obj = null;
		if( backingClassCode == IGiKbDefClass.CLASS_CODE) {
			obj = ((IGiKbSchemaObj)schema).getDefClassTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IGiKbDefClassObj realiseDefClass( IGiKbDefClassObj Obj ) {
		IGiKbDefClassObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IGiKbDefClassObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IGiKbDefClassObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByNameIdx != null ) {
				IGiKbDefClassByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			if( indexByBaseIdx != null ) {
				IGiKbDefClassByBaseIdxKey keyBaseIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newByBaseIdxKey();
				keyBaseIdx.setOptionalBaseId( keepObj.getOptionalBaseId() );
				Map<$implCommaIJavaOptAtomType$, IGiKbDefClassObj > mapBaseIdx = indexByBaseIdx.get( keyBaseIdx );
				if( mapBaseIdx != null ) {
					mapBaseIdx.remove( keepObj.getPKey() );
					if( mapBaseIdx.size() <= 0 ) {
						indexByBaseIdx.remove( keyBaseIdx );
					}
				}
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByNameIdx != null ) {
				IGiKbDefClassByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( indexByBaseIdx != null ) {
				IGiKbDefClassByBaseIdxKey keyBaseIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newByBaseIdxKey();
				keyBaseIdx.setOptionalBaseId( keepObj.getOptionalBaseId() );
				Map<$implCommaIJavaOptAtomType$, IGiKbDefClassObj > mapBaseIdx = indexByBaseIdx.get( keyBaseIdx );
				if( mapBaseIdx != null ) {
					mapBaseIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allDefClass != null ) {
				allDefClass.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allDefClass != null ) {
				allDefClass.put( keepObj.getPKey(), keepObj );
			}

			if( indexByNameIdx != null ) {
				IGiKbDefClassByNameIdxKey keyNameIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( indexByBaseIdx != null ) {
				IGiKbDefClassByBaseIdxKey keyBaseIdx =
					schema.getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newByBaseIdxKey();
				keyBaseIdx.setOptionalBaseId( keepObj.getOptionalBaseId() );
				Map<$implCommaIJavaOptAtomType$, IGiKbDefClassObj > mapBaseIdx = indexByBaseIdx.get( keyBaseIdx );
				if( mapBaseIdx != null ) {
					mapBaseIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IGiKbDefClassObj createDefClass( IGiKbDefClassObj Obj ) {
		IGiKbDefClassObj obj = Obj;
		IGiKbDefClass rec = obj.getDefClassRec();
		schema.getGiKbBackingStore().getTableDefClass().createDefClass(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IGiKbDefClassObj readDefClass( $implCommaIJavaOptAtomType$ pkey ) {
		return( readDefClass( pkey, false ) );
	}

	@Override
	public IGiKbDefClassObj readDefClass( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IGiKbDefClassObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IGiKbDefClass readRec = schema.getGiKbBackingStore().getTableDefClass().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getDefClassTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IGiKbDefClassObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IGiKbDefClassObj readCachedDefClass( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbDefClassObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeDefClass( IGiKbDefClassObj obj )
	{
		final String S_ProcName = "GiKbDefClassTableObj.reallyDeepDisposeDefClass() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IGiKbDefClassObj existing = readCachedDefClass( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IGiKbDefClassByNameIdxKey keyNameIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newByNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		IGiKbDefClassByBaseIdxKey keyBaseIdx = schema.getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newByBaseIdxKey();
		keyBaseIdx.setOptionalBaseId( existing.getOptionalBaseId() );



		if( indexByNameIdx != null ) {
			indexByNameIdx.remove( keyNameIdx );
		}

		if( indexByBaseIdx != null ) {
			if( indexByBaseIdx.containsKey( keyBaseIdx ) ) {
				indexByBaseIdx.get( keyBaseIdx ).remove( pkey );
				if( indexByBaseIdx.get( keyBaseIdx ).size() <= 0 ) {
					indexByBaseIdx.remove( keyBaseIdx );
				}
			}
		}


	}
	@Override
	public void deepDisposeDefClass( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbDefClassObj obj = readCachedDefClass( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IGiKbDefClassObj lockDefClass( $implCommaIJavaOptAtomType$ pkey ) {
		IGiKbDefClassObj locked = null;
		IGiKbDefClass lockRec = schema.getGiKbBackingStore().getTableDefClass().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getDefClassTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IGiKbDefClassObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockDefClass", pkey );
		}
		return( locked );
	}

	@Override
	public List<IGiKbDefClassObj> readAllDefClass() {
		return( readAllDefClass( false ) );
	}

	@Override
	public List<IGiKbDefClassObj> readAllDefClass( boolean forceRead ) {
		final String S_ProcName = "readAllDefClass";
		if( ( allDefClass == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbDefClassObj> map = new HashMap<$implCommaIJavaOptAtomType$,IGiKbDefClassObj>();
			allDefClass = map;
			IGiKbDefClass[] recList = schema.getGiKbBackingStore().getTableDefClass().readAllDerived( null );
			IGiKbDefClass rec;
			IGiKbDefClassObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbDefClassObj realised = (IGiKbDefClassObj)obj.realise();
			}
		}
		int len = allDefClass.size();
		IGiKbDefClassObj arr[] = new IGiKbDefClassObj[len];
		Iterator<IGiKbDefClassObj> valIter = allDefClass.values().iterator();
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
		ArrayList<IGiKbDefClassObj> arrayList = new ArrayList<IGiKbDefClassObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbDefClassObj> cmp = new Comparator<IGiKbDefClassObj>() {
			@Override
			public int compare( IGiKbDefClassObj lhs, IGiKbDefClassObj rhs ) {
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
		List<IGiKbDefClassObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IGiKbDefClassObj> readCachedAllDefClass() {
		final String S_ProcName = "readCachedAllDefClass";
		ArrayList<IGiKbDefClassObj> arrayList = new ArrayList<IGiKbDefClassObj>();
		if( allDefClass != null ) {
			int len = allDefClass.size();
			IGiKbDefClassObj arr[] = new IGiKbDefClassObj[len];
			Iterator<IGiKbDefClassObj> valIter = allDefClass.values().iterator();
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
		Comparator<IGiKbDefClassObj> cmp = new Comparator<IGiKbDefClassObj>() {
			public int compare( IGiKbDefClassObj lhs, IGiKbDefClassObj rhs ) {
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
	public IGiKbDefClassObj readDefClassByIdIdx( short Id )
	{
		return( readDefClassByIdIdx( Id,
			false ) );
	}

	@Override
	public IGiKbDefClassObj readDefClassByIdIdx( short Id, boolean forceRead )
	{
		IGiKbDefClassObj obj = readDefClass( Id, forceRead );
		return( obj );
	}

	@Override
	public IGiKbDefClassObj readDefClassByNameIdx( String Name )
	{
		return( readDefClassByNameIdx( Name,
			false ) );
	}

	@Override
	public IGiKbDefClassObj readDefClassByNameIdx( String Name, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IGiKbDefClassByNameIdxKey,
				IGiKbDefClassObj >();
		}
		IGiKbDefClassByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newByNameIdxKey();
		key.setRequiredName( Name );
		IGiKbDefClassObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			IGiKbDefClass rec = schema.getGiKbBackingStore().getTableDefClass().readDerivedByNameIdx( null,
				Name );
			if( rec != null ) {
				obj = schema.getDefClassTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IGiKbDefClassObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public List<IGiKbDefClassObj> readDefClassByBaseIdx( Short BaseId )
	{
		return( readDefClassByBaseIdx( BaseId,
			false ) );
	}

	@Override
	public List<IGiKbDefClassObj> readDefClassByBaseIdx( Short BaseId,
		boolean forceRead )
	{
		final String S_ProcName = "readDefClassByBaseIdx";
		IGiKbDefClassByBaseIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newByBaseIdxKey();
		key.setOptionalBaseId( BaseId );
		Map<$implCommaIJavaOptAtomType$, IGiKbDefClassObj> dict;
		if( indexByBaseIdx == null ) {
			indexByBaseIdx = new HashMap< IGiKbDefClassByBaseIdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbDefClassObj > >();
		}
		if( ( ! forceRead ) && indexByBaseIdx.containsKey( key ) ) {
			dict = indexByBaseIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IGiKbDefClassObj>();
			IGiKbDefClassObj obj;
			IGiKbDefClass[] recList = schema.getGiKbBackingStore().getTableDefClass().readDerivedByBaseIdx( null,
				BaseId );
			IGiKbDefClass rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getDefClassTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IGiKbDefClassObj realised = (IGiKbDefClassObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByBaseIdx.put( key, dict );
		}
		int len = dict.size();
		IGiKbDefClassObj arr[] = new IGiKbDefClassObj[len];
		Iterator<IGiKbDefClassObj> valIter = dict.values().iterator();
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
		ArrayList<IGiKbDefClassObj> arrayList = new ArrayList<IGiKbDefClassObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IGiKbDefClassObj> cmp = new Comparator<IGiKbDefClassObj>() {
			@Override
			public int compare( IGiKbDefClassObj lhs, IGiKbDefClassObj rhs ) {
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
		List<IGiKbDefClassObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IGiKbDefClassObj readCachedDefClassByIdIdx( short Id )
	{
		IGiKbDefClassObj obj = null;
		obj = readCachedDefClass( Id );
		return( obj );
	}

	@Override
	public IGiKbDefClassObj readCachedDefClassByNameIdx( String Name )
	{
		IGiKbDefClassObj obj = null;
		IGiKbDefClassByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newByNameIdxKey();
		key.setRequiredName( Name );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<IGiKbDefClassObj> valIter = members.values().iterator();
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
			Iterator<IGiKbDefClassObj> valIter = members.values().iterator();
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
	public List<IGiKbDefClassObj> readCachedDefClassByBaseIdx( Short BaseId )
	{
		final String S_ProcName = "readCachedDefClassByBaseIdx";
		IGiKbDefClassByBaseIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newByBaseIdxKey();
		key.setOptionalBaseId( BaseId );
		ArrayList<IGiKbDefClassObj> arrayList = new ArrayList<IGiKbDefClassObj>();
		if( indexByBaseIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbDefClassObj> dict;
			if( indexByBaseIdx.containsKey( key ) ) {
				dict = indexByBaseIdx.get( key );
				int len = dict.size();
				IGiKbDefClassObj arr[] = new IGiKbDefClassObj[len];
				Iterator<IGiKbDefClassObj> valIter = dict.values().iterator();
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
			IGiKbDefClassObj obj;
			Iterator<IGiKbDefClassObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IGiKbDefClassObj> cmp = new Comparator<IGiKbDefClassObj>() {
			@Override
			public int compare( IGiKbDefClassObj lhs, IGiKbDefClassObj rhs ) {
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
	public void deepDisposeDefClassByIdIdx( short Id )
	{
		IGiKbDefClassObj obj = readCachedDefClassByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeDefClassByNameIdx( String Name )
	{
		IGiKbDefClassObj obj = readCachedDefClassByNameIdx( Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeDefClassByBaseIdx( Short BaseId )
	{
		final String S_ProcName = "deepDisposeDefClassByBaseIdx";
		IGiKbDefClassObj obj;
		List<IGiKbDefClassObj> arrayList = readCachedDefClassByBaseIdx( BaseId );
		if( arrayList != null )  {
			Iterator<IGiKbDefClassObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IGiKbDefClassObj updateDefClass( IGiKbDefClassObj Obj ) {
		IGiKbDefClassObj obj = Obj;
		schema.getGiKbBackingStore().getTableDefClass().updateDefClass( null,
			Obj.getDefClassRec() );
		obj = (IGiKbDefClassObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteDefClass( IGiKbDefClassObj Obj ) {
		IGiKbDefClassObj obj = Obj;
		schema.getGiKbBackingStore().getTableDefClass().deleteDefClass( null,
			obj.getDefClassRec() );
		Obj.forget();
	}

	@Override
	public void deleteDefClassByIdIdx( short Id )
	{
		IGiKbDefClassObj obj = readDefClass(Id);
		if( obj != null ) {
			IGiKbDefClassEditObj editObj = (IGiKbDefClassEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IGiKbDefClassEditObj)obj.beginEdit();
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
		deepDisposeDefClassByIdIdx( Id );
	}

	@Override
	public void deleteDefClassByNameIdx( String Name )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IGiKbDefClassByNameIdxKey,
				IGiKbDefClassObj >();
		}
		IGiKbDefClassByNameIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newByNameIdxKey();
		key.setRequiredName( Name );
		IGiKbDefClassObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			schema.getGiKbBackingStore().getTableDefClass().deleteDefClassByNameIdx( null,
				Name );
			obj.forget();
		}
		else {
			schema.getGiKbBackingStore().getTableDefClass().deleteDefClassByNameIdx( null,
				Name );
		}
		deepDisposeDefClassByNameIdx( Name );
	}

	@Override
	public void deleteDefClassByBaseIdx( Short BaseId )
	{
		IGiKbDefClassByBaseIdxKey key = schema.getGiKbBackingStore().getGiKbFactory().getFactoryDefClass().newByBaseIdxKey();
		key.setOptionalBaseId( BaseId );
		if( indexByBaseIdx == null ) {
			indexByBaseIdx = new HashMap< IGiKbDefClassByBaseIdxKey,
				Map< $implCommaIJavaOptAtomType$, IGiKbDefClassObj > >();
		}
		if( indexByBaseIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IGiKbDefClassObj> dict = indexByBaseIdx.get( key );
			schema.getGiKbBackingStore().getTableDefClass().deleteDefClassByBaseIdx( null,
				BaseId );
			Iterator<IGiKbDefClassObj> iter = dict.values().iterator();
			IGiKbDefClassObj obj;
			List<IGiKbDefClassObj> toForget = new LinkedList<IGiKbDefClassObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByBaseIdx.remove( key );
		}
		else {
			schema.getGiKbBackingStore().getTableDefClass().deleteDefClassByBaseIdx( null,
				BaseId );
		}
		deepDisposeDefClassByBaseIdx( BaseId );
	}
}
