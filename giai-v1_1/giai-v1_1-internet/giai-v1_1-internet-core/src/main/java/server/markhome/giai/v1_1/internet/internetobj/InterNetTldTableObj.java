// Description: Java 25 Table Object implementation for Tld.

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

public class InterNetTldTableObj
	implements IInterNetTldTableObj
{
	protected IBusModelSchemaObj schema;
	protected static int runtimeClassCode = IInterNetTld.CLASS_CODE;
	protected static final int backingClassCode = IInterNetTld.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IInterNetTldObj> members;
	private Map<$implCommaIJavaOptAtomType$, IInterNetTldObj> allTld;
	private Map< IInterNetTldByTenantIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetTldObj > > indexByTenantIdx;
	private Map< IInterNetTldByNameIdxKey,
		IInterNetTldObj > indexByNameIdx;
	public static String TABLE_NAME = "Tld";
	public static String TABLE_DBNAME = "tlddef";

	public InterNetTldTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetTldObj>();
		allTld = null;
		indexByTenantIdx = null;
		indexByNameIdx = null;
	}

	public InterNetTldTableObj( IInterNetSchemaObj argSchema ) {
		schema = (IBusModelSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetTldObj>();
		allTld = null;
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
		return InterNetTldTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(InterNetTldTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		return( IInterNetTenantObj.class );
	}


	@Override
	public void minimizeMemory() {
		allTld = null;
		indexByTenantIdx = null;
		indexByNameIdx = null;
		List<IInterNetTldObj> toForget = new LinkedList<IInterNetTldObj>();
		IInterNetTldObj cur = null;
		Iterator<IInterNetTldObj> iter = members.values().iterator();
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
	 *	InterNetTldObj.
	 */
	@Override
	public IInterNetTldObj newInstance() {
		IInterNetTldObj inst = new InterNetTldObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	InterNetTldObj.
	 */
	@Override
	public IInterNetTldEditObj newEditInstance( IInterNetTldObj orig ) {
		IInterNetTldEditObj edit = new InterNetTldEditObj( orig );
		return( edit );
	}

	@Override
	public IInterNetTldObj constructByClassCode( int backingClassCode ) {
		IInterNetTldObj obj = null;
		if( backingClassCode == IInterNetTld.CLASS_CODE) {
			obj = ((IInterNetSchemaObj)schema).getTldTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IInterNetTldObj realiseTld( IInterNetTldObj Obj ) {
		IInterNetTldObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetTldObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IInterNetTldObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IInterNetTldByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTldObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetTldByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IInterNetTldByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTldObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetTldByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( allTld != null ) {
				allTld.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allTld != null ) {
				allTld.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IInterNetTldByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetTldObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetTldByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByNameIdxKey();
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IInterNetTldObj createTld( IInterNetTldObj Obj ) {
		IInterNetTldObj obj = Obj;
		IInterNetTld rec = obj.getTldRec();
		schema.getInterNetBackingStore().getTableTld().createTld(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IInterNetTldObj readTld( $implCommaIJavaOptAtomType$ pkey ) {
		return( readTld( pkey, false ) );
	}

	@Override
	public IInterNetTldObj readTld( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IInterNetTldObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IInterNetTld readRec = schema.getInterNetBackingStore().getTableTld().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getTldTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IInterNetTldObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetTldObj readCachedTld( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetTldObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeTld( IInterNetTldObj obj )
	{
		final String S_ProcName = "InterNetTldTableObj.reallyDeepDisposeTld() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetTldObj existing = readCachedTld( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IInterNetTldByTenantIdxKey keyTenantIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IInterNetTldByNameIdxKey keyNameIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByNameIdxKey();
		keyNameIdx.setRequiredName( existing.getRequiredName() );


					schema.getTopDomainTableObj().deepDisposeTopDomainByTldIdx( existing.getRequiredId() );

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
	public void deepDisposeTld( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetTldObj obj = readCachedTld( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetTldObj lockTld( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetTldObj locked = null;
		IInterNetTld lockRec = schema.getInterNetBackingStore().getTableTld().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getTldTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IInterNetTldObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockTld", pkey );
		}
		return( locked );
	}

	@Override
	public List<IInterNetTldObj> readAllTld() {
		return( readAllTld( false ) );
	}

	@Override
	public List<IInterNetTldObj> readAllTld( boolean forceRead ) {
		final String S_ProcName = "readAllTld";
		if( ( allTld == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTldObj> map = new HashMap<$implCommaIJavaOptAtomType$,IInterNetTldObj>();
			allTld = map;
			IInterNetTld[] recList = schema.getInterNetBackingStore().getTableTld().readAllDerived( null );
			IInterNetTld rec;
			IInterNetTldObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetTldObj realised = (IInterNetTldObj)obj.realise();
			}
		}
		int len = allTld.size();
		IInterNetTldObj arr[] = new IInterNetTldObj[len];
		Iterator<IInterNetTldObj> valIter = allTld.values().iterator();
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
		ArrayList<IInterNetTldObj> arrayList = new ArrayList<IInterNetTldObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetTldObj> cmp = new Comparator<IInterNetTldObj>() {
			@Override
			public int compare( IInterNetTldObj lhs, IInterNetTldObj rhs ) {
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
		List<IInterNetTldObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetTldObj> readCachedAllTld() {
		final String S_ProcName = "readCachedAllTld";
		ArrayList<IInterNetTldObj> arrayList = new ArrayList<IInterNetTldObj>();
		if( allTld != null ) {
			int len = allTld.size();
			IInterNetTldObj arr[] = new IInterNetTldObj[len];
			Iterator<IInterNetTldObj> valIter = allTld.values().iterator();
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
		Comparator<IInterNetTldObj> cmp = new Comparator<IInterNetTldObj>() {
			public int compare( IInterNetTldObj lhs, IInterNetTldObj rhs ) {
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
	public IInterNetTldObj readTldByIdIdx( ICFKeyHash256 Id )
	{
		return( readTldByIdIdx( Id,
			false ) );
	}

	@Override
	public IInterNetTldObj readTldByIdIdx( ICFKeyHash256 Id, boolean forceRead )
	{
		IInterNetTldObj obj = readTld( Id, forceRead );
		return( obj );
	}

	@Override
	public List<IInterNetTldObj> readTldByTenantIdx( ICFKeyHash256 TenantId )
	{
		return( readTldByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IInterNetTldObj> readTldByTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readTldByTenantIdx";
		IInterNetTldByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<$implCommaIJavaOptAtomType$, IInterNetTldObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IInterNetTldByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetTldObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetTldObj>();
			IInterNetTldObj obj;
			IInterNetTld[] recList = schema.getInterNetBackingStore().getTableTld().readDerivedByTenantIdx( null,
				TenantId );
			IInterNetTld rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getTldTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetTldObj realised = (IInterNetTldObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetTldObj arr[] = new IInterNetTldObj[len];
		Iterator<IInterNetTldObj> valIter = dict.values().iterator();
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
		ArrayList<IInterNetTldObj> arrayList = new ArrayList<IInterNetTldObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetTldObj> cmp = new Comparator<IInterNetTldObj>() {
			@Override
			public int compare( IInterNetTldObj lhs, IInterNetTldObj rhs ) {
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
		List<IInterNetTldObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IInterNetTldObj readTldByNameIdx( String Name )
	{
		return( readTldByNameIdx( Name,
			false ) );
	}

	@Override
	public IInterNetTldObj readTldByNameIdx( String Name, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IInterNetTldByNameIdxKey,
				IInterNetTldObj >();
		}
		IInterNetTldByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByNameIdxKey();
		key.setRequiredName( Name );
		IInterNetTldObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			IInterNetTld rec = schema.getInterNetBackingStore().getTableTld().readDerivedByNameIdx( null,
				Name );
			if( rec != null ) {
				obj = schema.getTldTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IInterNetTldObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetTldObj readCachedTldByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetTldObj obj = null;
		obj = readCachedTld( Id );
		return( obj );
	}

	@Override
	public List<IInterNetTldObj> readCachedTldByTenantIdx( ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "readCachedTldByTenantIdx";
		IInterNetTldByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IInterNetTldObj> arrayList = new ArrayList<IInterNetTldObj>();
		if( indexByTenantIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTldObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IInterNetTldObj arr[] = new IInterNetTldObj[len];
				Iterator<IInterNetTldObj> valIter = dict.values().iterator();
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
			IInterNetTldObj obj;
			Iterator<IInterNetTldObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetTldObj> cmp = new Comparator<IInterNetTldObj>() {
			@Override
			public int compare( IInterNetTldObj lhs, IInterNetTldObj rhs ) {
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
	public IInterNetTldObj readCachedTldByNameIdx( String Name )
	{
		IInterNetTldObj obj = null;
		IInterNetTldByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByNameIdxKey();
		key.setRequiredName( Name );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<IInterNetTldObj> valIter = members.values().iterator();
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
			Iterator<IInterNetTldObj> valIter = members.values().iterator();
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
	public void deepDisposeTldByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetTldObj obj = readCachedTldByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeTldByTenantIdx( ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "deepDisposeTldByTenantIdx";
		IInterNetTldObj obj;
		List<IInterNetTldObj> arrayList = readCachedTldByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IInterNetTldObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeTldByNameIdx( String Name )
	{
		IInterNetTldObj obj = readCachedTldByNameIdx( Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetTldObj updateTld( IInterNetTldObj Obj ) {
		IInterNetTldObj obj = Obj;
		schema.getInterNetBackingStore().getTableTld().updateTld( null,
			Obj.getTldRec() );
		obj = (IInterNetTldObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteTld( IInterNetTldObj Obj ) {
		IInterNetTldObj obj = Obj;
		schema.getInterNetBackingStore().getTableTld().deleteTld( null,
			obj.getTldRec() );
		Obj.forget();
	}

	@Override
	public void deleteTldByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetTldObj obj = readTld(Id);
		if( obj != null ) {
			IInterNetTldEditObj editObj = (IInterNetTldEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IInterNetTldEditObj)obj.beginEdit();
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
		deepDisposeTldByIdIdx( Id );
	}

	@Override
	public void deleteTldByTenantIdx( ICFKeyHash256 TenantId )
	{
		IInterNetTldByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IInterNetTldByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetTldObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetTldObj> dict = indexByTenantIdx.get( key );
			schema.getInterNetBackingStore().getTableTld().deleteTldByTenantIdx( null,
				TenantId );
			Iterator<IInterNetTldObj> iter = dict.values().iterator();
			IInterNetTldObj obj;
			List<IInterNetTldObj> toForget = new LinkedList<IInterNetTldObj>();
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
			schema.getInterNetBackingStore().getTableTld().deleteTldByTenantIdx( null,
				TenantId );
		}
		deepDisposeTldByTenantIdx( TenantId );
	}

	@Override
	public void deleteTldByNameIdx( String Name )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IInterNetTldByNameIdxKey,
				IInterNetTldObj >();
		}
		IInterNetTldByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryTld().newByNameIdxKey();
		key.setRequiredName( Name );
		IInterNetTldObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			schema.getInterNetBackingStore().getTableTld().deleteTldByNameIdx( null,
				Name );
			obj.forget();
		}
		else {
			schema.getInterNetBackingStore().getTableTld().deleteTldByNameIdx( null,
				Name );
		}
		deepDisposeTldByNameIdx( Name );
	}
}