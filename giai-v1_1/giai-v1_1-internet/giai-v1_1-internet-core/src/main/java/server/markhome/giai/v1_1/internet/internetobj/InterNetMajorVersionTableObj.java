// Description: Java 25 Table Object implementation for MajorVersion.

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

public class InterNetMajorVersionTableObj
	implements IInterNetMajorVersionTableObj
{
	protected IBusModelSchemaObj schema;
	protected static int runtimeClassCode = IInterNetMajorVersion.CLASS_CODE;
	protected static final int backingClassCode = IInterNetMajorVersion.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj> members;
	private Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj> allMajorVersion;
	private Map< IInterNetMajorVersionByTenantIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj > > indexByTenantIdx;
	private Map< IInterNetMajorVersionBySubProjectIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj > > indexBySubProjectIdx;
	private Map< IInterNetMajorVersionByNameIdxKey,
		IInterNetMajorVersionObj > indexByNameIdx;
	public static String TABLE_NAME = "MajorVersion";
	public static String TABLE_DBNAME = "mjvrdef";

	public InterNetMajorVersionTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj>();
		allMajorVersion = null;
		indexByTenantIdx = null;
		indexBySubProjectIdx = null;
		indexByNameIdx = null;
	}

	public InterNetMajorVersionTableObj( IInterNetSchemaObj argSchema ) {
		schema = (IBusModelSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj>();
		allMajorVersion = null;
		indexByTenantIdx = null;
		indexBySubProjectIdx = null;
		indexByNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return InterNetMajorVersionTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(InterNetMajorVersionTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allMajorVersion = null;
		indexByTenantIdx = null;
		indexBySubProjectIdx = null;
		indexByNameIdx = null;
		List<IInterNetMajorVersionObj> toForget = new LinkedList<IInterNetMajorVersionObj>();
		IInterNetMajorVersionObj cur = null;
		Iterator<IInterNetMajorVersionObj> iter = members.values().iterator();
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
	 *	InterNetMajorVersionObj.
	 */
	@Override
	public IInterNetMajorVersionObj newInstance() {
		IInterNetMajorVersionObj inst = new InterNetMajorVersionObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	InterNetMajorVersionObj.
	 */
	@Override
	public IInterNetMajorVersionEditObj newEditInstance( IInterNetMajorVersionObj orig ) {
		IInterNetMajorVersionEditObj edit = new InterNetMajorVersionEditObj( orig );
		return( edit );
	}

	@Override
	public IInterNetMajorVersionObj constructByClassCode( int backingClassCode ) {
		IInterNetMajorVersionObj obj = null;
		if( backingClassCode == IInterNetMajorVersion.CLASS_CODE) {
			obj = ((IInterNetSchemaObj)schema).getMajorVersionTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IInterNetMajorVersionObj realiseMajorVersion( IInterNetMajorVersionObj Obj ) {
		IInterNetMajorVersionObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetMajorVersionObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IInterNetMajorVersionObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IInterNetMajorVersionByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexBySubProjectIdx != null ) {
				IInterNetMajorVersionBySubProjectIdxKey keySubProjectIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newBySubProjectIdxKey();
				keySubProjectIdx.setRequiredSubProjectId( keepObj.getRequiredSubProjectId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj > mapSubProjectIdx = indexBySubProjectIdx.get( keySubProjectIdx );
				if( mapSubProjectIdx != null ) {
					mapSubProjectIdx.remove( keepObj.getPKey() );
					if( mapSubProjectIdx.size() <= 0 ) {
						indexBySubProjectIdx.remove( keySubProjectIdx );
					}
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetMajorVersionByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newByNameIdxKey();
				keyNameIdx.setRequiredSubProjectId( keepObj.getRequiredSubProjectId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IInterNetMajorVersionByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexBySubProjectIdx != null ) {
				IInterNetMajorVersionBySubProjectIdxKey keySubProjectIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newBySubProjectIdxKey();
				keySubProjectIdx.setRequiredSubProjectId( keepObj.getRequiredSubProjectId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj > mapSubProjectIdx = indexBySubProjectIdx.get( keySubProjectIdx );
				if( mapSubProjectIdx != null ) {
					mapSubProjectIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetMajorVersionByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newByNameIdxKey();
				keyNameIdx.setRequiredSubProjectId( keepObj.getRequiredSubProjectId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( allMajorVersion != null ) {
				allMajorVersion.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allMajorVersion != null ) {
				allMajorVersion.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IInterNetMajorVersionByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexBySubProjectIdx != null ) {
				IInterNetMajorVersionBySubProjectIdxKey keySubProjectIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newBySubProjectIdxKey();
				keySubProjectIdx.setRequiredSubProjectId( keepObj.getRequiredSubProjectId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj > mapSubProjectIdx = indexBySubProjectIdx.get( keySubProjectIdx );
				if( mapSubProjectIdx != null ) {
					mapSubProjectIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetMajorVersionByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newByNameIdxKey();
				keyNameIdx.setRequiredSubProjectId( keepObj.getRequiredSubProjectId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IInterNetMajorVersionObj createMajorVersion( IInterNetMajorVersionObj Obj ) {
		IInterNetMajorVersionObj obj = Obj;
		IInterNetMajorVersion rec = obj.getMajorVersionRec();
		schema.getInterNetBackingStore().getTableMajorVersion().createMajorVersion(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IInterNetMajorVersionObj readMajorVersion( $implCommaIJavaOptAtomType$ pkey ) {
		return( readMajorVersion( pkey, false ) );
	}

	@Override
	public IInterNetMajorVersionObj readMajorVersion( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IInterNetMajorVersionObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IInterNetMajorVersion readRec = schema.getInterNetBackingStore().getTableMajorVersion().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getMajorVersionTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IInterNetMajorVersionObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetMajorVersionObj readCachedMajorVersion( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetMajorVersionObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeMajorVersion( IInterNetMajorVersionObj obj )
	{
		final String S_ProcName = "InterNetMajorVersionTableObj.reallyDeepDisposeMajorVersion() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetMajorVersionObj existing = readCachedMajorVersion( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IInterNetMajorVersionByTenantIdxKey keyTenantIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IInterNetMajorVersionBySubProjectIdxKey keySubProjectIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newBySubProjectIdxKey();
		keySubProjectIdx.setRequiredSubProjectId( existing.getRequiredSubProjectId() );

		IInterNetMajorVersionByNameIdxKey keyNameIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newByNameIdxKey();
		keyNameIdx.setRequiredSubProjectId( existing.getRequiredSubProjectId() );
		keyNameIdx.setRequiredName( existing.getRequiredName() );


					schema.getMinorVersionTableObj().deepDisposeMinorVersionByMajorVerIdx( existing.getRequiredId() );

		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexBySubProjectIdx != null ) {
			if( indexBySubProjectIdx.containsKey( keySubProjectIdx ) ) {
				indexBySubProjectIdx.get( keySubProjectIdx ).remove( pkey );
				if( indexBySubProjectIdx.get( keySubProjectIdx ).size() <= 0 ) {
					indexBySubProjectIdx.remove( keySubProjectIdx );
				}
			}
		}

		if( indexByNameIdx != null ) {
			indexByNameIdx.remove( keyNameIdx );
		}


	}
	@Override
	public void deepDisposeMajorVersion( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetMajorVersionObj obj = readCachedMajorVersion( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetMajorVersionObj lockMajorVersion( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetMajorVersionObj locked = null;
		IInterNetMajorVersion lockRec = schema.getInterNetBackingStore().getTableMajorVersion().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getMajorVersionTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IInterNetMajorVersionObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockMajorVersion", pkey );
		}
		return( locked );
	}

	@Override
	public List<IInterNetMajorVersionObj> readAllMajorVersion() {
		return( readAllMajorVersion( false ) );
	}

	@Override
	public List<IInterNetMajorVersionObj> readAllMajorVersion( boolean forceRead ) {
		final String S_ProcName = "readAllMajorVersion";
		if( ( allMajorVersion == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj> map = new HashMap<$implCommaIJavaOptAtomType$,IInterNetMajorVersionObj>();
			allMajorVersion = map;
			IInterNetMajorVersion[] recList = schema.getInterNetBackingStore().getTableMajorVersion().readAllDerived( null );
			IInterNetMajorVersion rec;
			IInterNetMajorVersionObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetMajorVersionObj realised = (IInterNetMajorVersionObj)obj.realise();
			}
		}
		int len = allMajorVersion.size();
		IInterNetMajorVersionObj arr[] = new IInterNetMajorVersionObj[len];
		Iterator<IInterNetMajorVersionObj> valIter = allMajorVersion.values().iterator();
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
		ArrayList<IInterNetMajorVersionObj> arrayList = new ArrayList<IInterNetMajorVersionObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetMajorVersionObj> cmp = new Comparator<IInterNetMajorVersionObj>() {
			@Override
			public int compare( IInterNetMajorVersionObj lhs, IInterNetMajorVersionObj rhs ) {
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
		List<IInterNetMajorVersionObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetMajorVersionObj> readCachedAllMajorVersion() {
		final String S_ProcName = "readCachedAllMajorVersion";
		ArrayList<IInterNetMajorVersionObj> arrayList = new ArrayList<IInterNetMajorVersionObj>();
		if( allMajorVersion != null ) {
			int len = allMajorVersion.size();
			IInterNetMajorVersionObj arr[] = new IInterNetMajorVersionObj[len];
			Iterator<IInterNetMajorVersionObj> valIter = allMajorVersion.values().iterator();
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
		Comparator<IInterNetMajorVersionObj> cmp = new Comparator<IInterNetMajorVersionObj>() {
			public int compare( IInterNetMajorVersionObj lhs, IInterNetMajorVersionObj rhs ) {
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
	public IInterNetMajorVersionObj readMajorVersionByIdIdx( ICFKeyHash256 Id )
	{
		return( readMajorVersionByIdIdx( Id,
			false ) );
	}

	@Override
	public IInterNetMajorVersionObj readMajorVersionByIdIdx( ICFKeyHash256 Id, boolean forceRead )
	{
		IInterNetMajorVersionObj obj = readMajorVersion( Id, forceRead );
		return( obj );
	}

	@Override
	public List<IInterNetMajorVersionObj> readMajorVersionByTenantIdx( ICFKeyHash256 TenantId )
	{
		return( readMajorVersionByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IInterNetMajorVersionObj> readMajorVersionByTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readMajorVersionByTenantIdx";
		IInterNetMajorVersionByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IInterNetMajorVersionByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetMajorVersionObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj>();
			IInterNetMajorVersionObj obj;
			IInterNetMajorVersion[] recList = schema.getInterNetBackingStore().getTableMajorVersion().readDerivedByTenantIdx( null,
				TenantId );
			IInterNetMajorVersion rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getMajorVersionTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetMajorVersionObj realised = (IInterNetMajorVersionObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetMajorVersionObj arr[] = new IInterNetMajorVersionObj[len];
		Iterator<IInterNetMajorVersionObj> valIter = dict.values().iterator();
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
		ArrayList<IInterNetMajorVersionObj> arrayList = new ArrayList<IInterNetMajorVersionObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetMajorVersionObj> cmp = new Comparator<IInterNetMajorVersionObj>() {
			@Override
			public int compare( IInterNetMajorVersionObj lhs, IInterNetMajorVersionObj rhs ) {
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
		List<IInterNetMajorVersionObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetMajorVersionObj> readMajorVersionBySubProjectIdx( ICFKeyHash256 SubProjectId )
	{
		return( readMajorVersionBySubProjectIdx( SubProjectId,
			false ) );
	}

	@Override
	public List<IInterNetMajorVersionObj> readMajorVersionBySubProjectIdx( ICFKeyHash256 SubProjectId,
		boolean forceRead )
	{
		final String S_ProcName = "readMajorVersionBySubProjectIdx";
		IInterNetMajorVersionBySubProjectIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newBySubProjectIdxKey();
		key.setRequiredSubProjectId( SubProjectId );
		Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj> dict;
		if( indexBySubProjectIdx == null ) {
			indexBySubProjectIdx = new HashMap< IInterNetMajorVersionBySubProjectIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetMajorVersionObj > >();
		}
		if( ( ! forceRead ) && indexBySubProjectIdx.containsKey( key ) ) {
			dict = indexBySubProjectIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj>();
			IInterNetMajorVersionObj obj;
			IInterNetMajorVersion[] recList = schema.getInterNetBackingStore().getTableMajorVersion().readDerivedBySubProjectIdx( null,
				SubProjectId );
			IInterNetMajorVersion rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getMajorVersionTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetMajorVersionObj realised = (IInterNetMajorVersionObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexBySubProjectIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetMajorVersionObj arr[] = new IInterNetMajorVersionObj[len];
		Iterator<IInterNetMajorVersionObj> valIter = dict.values().iterator();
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
		ArrayList<IInterNetMajorVersionObj> arrayList = new ArrayList<IInterNetMajorVersionObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetMajorVersionObj> cmp = new Comparator<IInterNetMajorVersionObj>() {
			@Override
			public int compare( IInterNetMajorVersionObj lhs, IInterNetMajorVersionObj rhs ) {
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
		List<IInterNetMajorVersionObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IInterNetMajorVersionObj readMajorVersionByNameIdx( ICFKeyHash256 SubProjectId,
		String Name )
	{
		return( readMajorVersionByNameIdx( SubProjectId,
			Name,
			false ) );
	}

	@Override
	public IInterNetMajorVersionObj readMajorVersionByNameIdx( ICFKeyHash256 SubProjectId,
		String Name, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IInterNetMajorVersionByNameIdxKey,
				IInterNetMajorVersionObj >();
		}
		IInterNetMajorVersionByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newByNameIdxKey();
		key.setRequiredSubProjectId( SubProjectId );
		key.setRequiredName( Name );
		IInterNetMajorVersionObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			IInterNetMajorVersion rec = schema.getInterNetBackingStore().getTableMajorVersion().readDerivedByNameIdx( null,
				SubProjectId,
				Name );
			if( rec != null ) {
				obj = schema.getMajorVersionTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IInterNetMajorVersionObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetMajorVersionObj readCachedMajorVersionByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetMajorVersionObj obj = null;
		obj = readCachedMajorVersion( Id );
		return( obj );
	}

	@Override
	public List<IInterNetMajorVersionObj> readCachedMajorVersionByTenantIdx( ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "readCachedMajorVersionByTenantIdx";
		IInterNetMajorVersionByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IInterNetMajorVersionObj> arrayList = new ArrayList<IInterNetMajorVersionObj>();
		if( indexByTenantIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IInterNetMajorVersionObj arr[] = new IInterNetMajorVersionObj[len];
				Iterator<IInterNetMajorVersionObj> valIter = dict.values().iterator();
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
			IInterNetMajorVersionObj obj;
			Iterator<IInterNetMajorVersionObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetMajorVersionObj> cmp = new Comparator<IInterNetMajorVersionObj>() {
			@Override
			public int compare( IInterNetMajorVersionObj lhs, IInterNetMajorVersionObj rhs ) {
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
	public List<IInterNetMajorVersionObj> readCachedMajorVersionBySubProjectIdx( ICFKeyHash256 SubProjectId )
	{
		final String S_ProcName = "readCachedMajorVersionBySubProjectIdx";
		IInterNetMajorVersionBySubProjectIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newBySubProjectIdxKey();
		key.setRequiredSubProjectId( SubProjectId );
		ArrayList<IInterNetMajorVersionObj> arrayList = new ArrayList<IInterNetMajorVersionObj>();
		if( indexBySubProjectIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj> dict;
			if( indexBySubProjectIdx.containsKey( key ) ) {
				dict = indexBySubProjectIdx.get( key );
				int len = dict.size();
				IInterNetMajorVersionObj arr[] = new IInterNetMajorVersionObj[len];
				Iterator<IInterNetMajorVersionObj> valIter = dict.values().iterator();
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
			IInterNetMajorVersionObj obj;
			Iterator<IInterNetMajorVersionObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetMajorVersionObj> cmp = new Comparator<IInterNetMajorVersionObj>() {
			@Override
			public int compare( IInterNetMajorVersionObj lhs, IInterNetMajorVersionObj rhs ) {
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
	public IInterNetMajorVersionObj readCachedMajorVersionByNameIdx( ICFKeyHash256 SubProjectId,
		String Name )
	{
		IInterNetMajorVersionObj obj = null;
		IInterNetMajorVersionByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newByNameIdxKey();
		key.setRequiredSubProjectId( SubProjectId );
		key.setRequiredName( Name );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<IInterNetMajorVersionObj> valIter = members.values().iterator();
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
			Iterator<IInterNetMajorVersionObj> valIter = members.values().iterator();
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
	public void deepDisposeMajorVersionByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetMajorVersionObj obj = readCachedMajorVersionByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeMajorVersionByTenantIdx( ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "deepDisposeMajorVersionByTenantIdx";
		IInterNetMajorVersionObj obj;
		List<IInterNetMajorVersionObj> arrayList = readCachedMajorVersionByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IInterNetMajorVersionObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeMajorVersionBySubProjectIdx( ICFKeyHash256 SubProjectId )
	{
		final String S_ProcName = "deepDisposeMajorVersionBySubProjectIdx";
		IInterNetMajorVersionObj obj;
		List<IInterNetMajorVersionObj> arrayList = readCachedMajorVersionBySubProjectIdx( SubProjectId );
		if( arrayList != null )  {
			Iterator<IInterNetMajorVersionObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeMajorVersionByNameIdx( ICFKeyHash256 SubProjectId,
		String Name )
	{
		IInterNetMajorVersionObj obj = readCachedMajorVersionByNameIdx( SubProjectId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetMajorVersionObj updateMajorVersion( IInterNetMajorVersionObj Obj ) {
		IInterNetMajorVersionObj obj = Obj;
		schema.getInterNetBackingStore().getTableMajorVersion().updateMajorVersion( null,
			Obj.getMajorVersionRec() );
		obj = (IInterNetMajorVersionObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteMajorVersion( IInterNetMajorVersionObj Obj ) {
		IInterNetMajorVersionObj obj = Obj;
		schema.getInterNetBackingStore().getTableMajorVersion().deleteMajorVersion( null,
			obj.getMajorVersionRec() );
		Obj.forget();
	}

	@Override
	public void deleteMajorVersionByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetMajorVersionObj obj = readMajorVersion(Id);
		if( obj != null ) {
			IInterNetMajorVersionEditObj editObj = (IInterNetMajorVersionEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IInterNetMajorVersionEditObj)obj.beginEdit();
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
		deepDisposeMajorVersionByIdIdx( Id );
	}

	@Override
	public void deleteMajorVersionByTenantIdx( ICFKeyHash256 TenantId )
	{
		IInterNetMajorVersionByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IInterNetMajorVersionByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetMajorVersionObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj> dict = indexByTenantIdx.get( key );
			schema.getInterNetBackingStore().getTableMajorVersion().deleteMajorVersionByTenantIdx( null,
				TenantId );
			Iterator<IInterNetMajorVersionObj> iter = dict.values().iterator();
			IInterNetMajorVersionObj obj;
			List<IInterNetMajorVersionObj> toForget = new LinkedList<IInterNetMajorVersionObj>();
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
			schema.getInterNetBackingStore().getTableMajorVersion().deleteMajorVersionByTenantIdx( null,
				TenantId );
		}
		deepDisposeMajorVersionByTenantIdx( TenantId );
	}

	@Override
	public void deleteMajorVersionBySubProjectIdx( ICFKeyHash256 SubProjectId )
	{
		IInterNetMajorVersionBySubProjectIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newBySubProjectIdxKey();
		key.setRequiredSubProjectId( SubProjectId );
		if( indexBySubProjectIdx == null ) {
			indexBySubProjectIdx = new HashMap< IInterNetMajorVersionBySubProjectIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetMajorVersionObj > >();
		}
		if( indexBySubProjectIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetMajorVersionObj> dict = indexBySubProjectIdx.get( key );
			schema.getInterNetBackingStore().getTableMajorVersion().deleteMajorVersionBySubProjectIdx( null,
				SubProjectId );
			Iterator<IInterNetMajorVersionObj> iter = dict.values().iterator();
			IInterNetMajorVersionObj obj;
			List<IInterNetMajorVersionObj> toForget = new LinkedList<IInterNetMajorVersionObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexBySubProjectIdx.remove( key );
		}
		else {
			schema.getInterNetBackingStore().getTableMajorVersion().deleteMajorVersionBySubProjectIdx( null,
				SubProjectId );
		}
		deepDisposeMajorVersionBySubProjectIdx( SubProjectId );
	}

	@Override
	public void deleteMajorVersionByNameIdx( ICFKeyHash256 SubProjectId,
		String Name )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IInterNetMajorVersionByNameIdxKey,
				IInterNetMajorVersionObj >();
		}
		IInterNetMajorVersionByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryMajorVersion().newByNameIdxKey();
		key.setRequiredSubProjectId( SubProjectId );
		key.setRequiredName( Name );
		IInterNetMajorVersionObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			schema.getInterNetBackingStore().getTableMajorVersion().deleteMajorVersionByNameIdx( null,
				SubProjectId,
				Name );
			obj.forget();
		}
		else {
			schema.getInterNetBackingStore().getTableMajorVersion().deleteMajorVersionByNameIdx( null,
				SubProjectId,
				Name );
		}
		deepDisposeMajorVersionByNameIdx( SubProjectId,
				Name );
	}
}