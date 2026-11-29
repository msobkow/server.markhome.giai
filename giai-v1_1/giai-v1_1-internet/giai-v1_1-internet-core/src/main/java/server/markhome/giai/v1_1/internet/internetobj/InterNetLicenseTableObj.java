// Description: Java 25 Table Object implementation for License.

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

public class InterNetLicenseTableObj
	implements IInterNetLicenseTableObj
{
	protected IBusModelSchemaObj schema;
	protected static int runtimeClassCode = IInterNetLicense.CLASS_CODE;
	protected static final int backingClassCode = IInterNetLicense.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj> members;
	private Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj> allLicense;
	private Map< IInterNetLicenseByLicnTenantIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj > > indexByLicnTenantIdx;
	private Map< IInterNetLicenseByDomainIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj > > indexByDomainIdx;
	private Map< IInterNetLicenseByUNameIdxKey,
		IInterNetLicenseObj > indexByUNameIdx;
	public static String TABLE_NAME = "License";
	public static String TABLE_DBNAME = "licn";

	public InterNetLicenseTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetLicenseObj>();
		allLicense = null;
		indexByLicnTenantIdx = null;
		indexByDomainIdx = null;
		indexByUNameIdx = null;
	}

	public InterNetLicenseTableObj( IInterNetSchemaObj argSchema ) {
		schema = (IBusModelSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetLicenseObj>();
		allLicense = null;
		indexByLicnTenantIdx = null;
		indexByDomainIdx = null;
		indexByUNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return InterNetLicenseTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(InterNetLicenseTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allLicense = null;
		indexByLicnTenantIdx = null;
		indexByDomainIdx = null;
		indexByUNameIdx = null;
		List<IInterNetLicenseObj> toForget = new LinkedList<IInterNetLicenseObj>();
		IInterNetLicenseObj cur = null;
		Iterator<IInterNetLicenseObj> iter = members.values().iterator();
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
	 *	InterNetLicenseObj.
	 */
	@Override
	public IInterNetLicenseObj newInstance() {
		IInterNetLicenseObj inst = new InterNetLicenseObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	InterNetLicenseObj.
	 */
	@Override
	public IInterNetLicenseEditObj newEditInstance( IInterNetLicenseObj orig ) {
		IInterNetLicenseEditObj edit = new InterNetLicenseEditObj( orig );
		return( edit );
	}

	@Override
	public IInterNetLicenseObj constructByClassCode( int backingClassCode ) {
		IInterNetLicenseObj obj = null;
		if( backingClassCode == IInterNetLicense.CLASS_CODE) {
			obj = ((IInterNetSchemaObj)schema).getLicenseTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IInterNetLicenseObj realiseLicense( IInterNetLicenseObj Obj ) {
		IInterNetLicenseObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetLicenseObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IInterNetLicenseObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByLicnTenantIdx != null ) {
				IInterNetLicenseByLicnTenantIdxKey keyLicnTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByLicnTenantIdxKey();
				keyLicnTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj > mapLicnTenantIdx = indexByLicnTenantIdx.get( keyLicnTenantIdx );
				if( mapLicnTenantIdx != null ) {
					mapLicnTenantIdx.remove( keepObj.getPKey() );
					if( mapLicnTenantIdx.size() <= 0 ) {
						indexByLicnTenantIdx.remove( keyLicnTenantIdx );
					}
				}
			}

			if( indexByDomainIdx != null ) {
				IInterNetLicenseByDomainIdxKey keyDomainIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByDomainIdxKey();
				keyDomainIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj > mapDomainIdx = indexByDomainIdx.get( keyDomainIdx );
				if( mapDomainIdx != null ) {
					mapDomainIdx.remove( keepObj.getPKey() );
					if( mapDomainIdx.size() <= 0 ) {
						indexByDomainIdx.remove( keyDomainIdx );
					}
				}
			}

			if( indexByUNameIdx != null ) {
				IInterNetLicenseByUNameIdxKey keyUNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByUNameIdxKey();
				keyUNameIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.remove( keyUNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByLicnTenantIdx != null ) {
				IInterNetLicenseByLicnTenantIdxKey keyLicnTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByLicnTenantIdxKey();
				keyLicnTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj > mapLicnTenantIdx = indexByLicnTenantIdx.get( keyLicnTenantIdx );
				if( mapLicnTenantIdx != null ) {
					mapLicnTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByDomainIdx != null ) {
				IInterNetLicenseByDomainIdxKey keyDomainIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByDomainIdxKey();
				keyDomainIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj > mapDomainIdx = indexByDomainIdx.get( keyDomainIdx );
				if( mapDomainIdx != null ) {
					mapDomainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				IInterNetLicenseByUNameIdxKey keyUNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByUNameIdxKey();
				keyUNameIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( allLicense != null ) {
				allLicense.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allLicense != null ) {
				allLicense.put( keepObj.getPKey(), keepObj );
			}

			if( indexByLicnTenantIdx != null ) {
				IInterNetLicenseByLicnTenantIdxKey keyLicnTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByLicnTenantIdxKey();
				keyLicnTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj > mapLicnTenantIdx = indexByLicnTenantIdx.get( keyLicnTenantIdx );
				if( mapLicnTenantIdx != null ) {
					mapLicnTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByDomainIdx != null ) {
				IInterNetLicenseByDomainIdxKey keyDomainIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByDomainIdxKey();
				keyDomainIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj > mapDomainIdx = indexByDomainIdx.get( keyDomainIdx );
				if( mapDomainIdx != null ) {
					mapDomainIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				IInterNetLicenseByUNameIdxKey keyUNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByUNameIdxKey();
				keyUNameIdx.setRequiredTopDomainId( keepObj.getRequiredTopDomainId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IInterNetLicenseObj createLicense( IInterNetLicenseObj Obj ) {
		IInterNetLicenseObj obj = Obj;
		IInterNetLicense rec = obj.getLicenseRec();
		schema.getInterNetBackingStore().getTableLicense().createLicense(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IInterNetLicenseObj readLicense( $implCommaIJavaOptAtomType$ pkey ) {
		return( readLicense( pkey, false ) );
	}

	@Override
	public IInterNetLicenseObj readLicense( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IInterNetLicenseObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IInterNetLicense readRec = schema.getInterNetBackingStore().getTableLicense().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getLicenseTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IInterNetLicenseObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetLicenseObj readCachedLicense( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetLicenseObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeLicense( IInterNetLicenseObj obj )
	{
		final String S_ProcName = "InterNetLicenseTableObj.reallyDeepDisposeLicense() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetLicenseObj existing = readCachedLicense( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IInterNetLicenseByLicnTenantIdxKey keyLicnTenantIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByLicnTenantIdxKey();
		keyLicnTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IInterNetLicenseByDomainIdxKey keyDomainIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByDomainIdxKey();
		keyDomainIdx.setRequiredTopDomainId( existing.getRequiredTopDomainId() );

		IInterNetLicenseByUNameIdxKey keyUNameIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByUNameIdxKey();
		keyUNameIdx.setRequiredTopDomainId( existing.getRequiredTopDomainId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );



		if( indexByLicnTenantIdx != null ) {
			if( indexByLicnTenantIdx.containsKey( keyLicnTenantIdx ) ) {
				indexByLicnTenantIdx.get( keyLicnTenantIdx ).remove( pkey );
				if( indexByLicnTenantIdx.get( keyLicnTenantIdx ).size() <= 0 ) {
					indexByLicnTenantIdx.remove( keyLicnTenantIdx );
				}
			}
		}

		if( indexByDomainIdx != null ) {
			if( indexByDomainIdx.containsKey( keyDomainIdx ) ) {
				indexByDomainIdx.get( keyDomainIdx ).remove( pkey );
				if( indexByDomainIdx.get( keyDomainIdx ).size() <= 0 ) {
					indexByDomainIdx.remove( keyDomainIdx );
				}
			}
		}

		if( indexByUNameIdx != null ) {
			indexByUNameIdx.remove( keyUNameIdx );
		}


	}
	@Override
	public void deepDisposeLicense( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetLicenseObj obj = readCachedLicense( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetLicenseObj lockLicense( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetLicenseObj locked = null;
		IInterNetLicense lockRec = schema.getInterNetBackingStore().getTableLicense().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getLicenseTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IInterNetLicenseObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockLicense", pkey );
		}
		return( locked );
	}

	@Override
	public List<IInterNetLicenseObj> readAllLicense() {
		return( readAllLicense( false ) );
	}

	@Override
	public List<IInterNetLicenseObj> readAllLicense( boolean forceRead ) {
		final String S_ProcName = "readAllLicense";
		if( ( allLicense == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj> map = new HashMap<$implCommaIJavaOptAtomType$,IInterNetLicenseObj>();
			allLicense = map;
			IInterNetLicense[] recList = schema.getInterNetBackingStore().getTableLicense().readAllDerived( null );
			IInterNetLicense rec;
			IInterNetLicenseObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetLicenseObj realised = (IInterNetLicenseObj)obj.realise();
			}
		}
		int len = allLicense.size();
		IInterNetLicenseObj arr[] = new IInterNetLicenseObj[len];
		Iterator<IInterNetLicenseObj> valIter = allLicense.values().iterator();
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
		ArrayList<IInterNetLicenseObj> arrayList = new ArrayList<IInterNetLicenseObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetLicenseObj> cmp = new Comparator<IInterNetLicenseObj>() {
			@Override
			public int compare( IInterNetLicenseObj lhs, IInterNetLicenseObj rhs ) {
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
		List<IInterNetLicenseObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetLicenseObj> readCachedAllLicense() {
		final String S_ProcName = "readCachedAllLicense";
		ArrayList<IInterNetLicenseObj> arrayList = new ArrayList<IInterNetLicenseObj>();
		if( allLicense != null ) {
			int len = allLicense.size();
			IInterNetLicenseObj arr[] = new IInterNetLicenseObj[len];
			Iterator<IInterNetLicenseObj> valIter = allLicense.values().iterator();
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
		Comparator<IInterNetLicenseObj> cmp = new Comparator<IInterNetLicenseObj>() {
			public int compare( IInterNetLicenseObj lhs, IInterNetLicenseObj rhs ) {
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
	public IInterNetLicenseObj readLicenseByIdIdx( ICFKeyHash256 Id )
	{
		return( readLicenseByIdIdx( Id,
			false ) );
	}

	@Override
	public IInterNetLicenseObj readLicenseByIdIdx( ICFKeyHash256 Id, boolean forceRead )
	{
		IInterNetLicenseObj obj = readLicense( Id, forceRead );
		return( obj );
	}

	@Override
	public List<IInterNetLicenseObj> readLicenseByLicnTenantIdx( ICFKeyHash256 TenantId )
	{
		return( readLicenseByLicnTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IInterNetLicenseObj> readLicenseByLicnTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readLicenseByLicnTenantIdx";
		IInterNetLicenseByLicnTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByLicnTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj> dict;
		if( indexByLicnTenantIdx == null ) {
			indexByLicnTenantIdx = new HashMap< IInterNetLicenseByLicnTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetLicenseObj > >();
		}
		if( ( ! forceRead ) && indexByLicnTenantIdx.containsKey( key ) ) {
			dict = indexByLicnTenantIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetLicenseObj>();
			IInterNetLicenseObj obj;
			IInterNetLicense[] recList = schema.getInterNetBackingStore().getTableLicense().readDerivedByLicnTenantIdx( null,
				TenantId );
			IInterNetLicense rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getLicenseTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetLicenseObj realised = (IInterNetLicenseObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByLicnTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetLicenseObj arr[] = new IInterNetLicenseObj[len];
		Iterator<IInterNetLicenseObj> valIter = dict.values().iterator();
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
		ArrayList<IInterNetLicenseObj> arrayList = new ArrayList<IInterNetLicenseObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetLicenseObj> cmp = new Comparator<IInterNetLicenseObj>() {
			@Override
			public int compare( IInterNetLicenseObj lhs, IInterNetLicenseObj rhs ) {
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
		List<IInterNetLicenseObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetLicenseObj> readLicenseByDomainIdx( ICFKeyHash256 TopDomainId )
	{
		return( readLicenseByDomainIdx( TopDomainId,
			false ) );
	}

	@Override
	public List<IInterNetLicenseObj> readLicenseByDomainIdx( ICFKeyHash256 TopDomainId,
		boolean forceRead )
	{
		final String S_ProcName = "readLicenseByDomainIdx";
		IInterNetLicenseByDomainIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByDomainIdxKey();
		key.setRequiredTopDomainId( TopDomainId );
		Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj> dict;
		if( indexByDomainIdx == null ) {
			indexByDomainIdx = new HashMap< IInterNetLicenseByDomainIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetLicenseObj > >();
		}
		if( ( ! forceRead ) && indexByDomainIdx.containsKey( key ) ) {
			dict = indexByDomainIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetLicenseObj>();
			IInterNetLicenseObj obj;
			IInterNetLicense[] recList = schema.getInterNetBackingStore().getTableLicense().readDerivedByDomainIdx( null,
				TopDomainId );
			IInterNetLicense rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getLicenseTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetLicenseObj realised = (IInterNetLicenseObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByDomainIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetLicenseObj arr[] = new IInterNetLicenseObj[len];
		Iterator<IInterNetLicenseObj> valIter = dict.values().iterator();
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
		ArrayList<IInterNetLicenseObj> arrayList = new ArrayList<IInterNetLicenseObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetLicenseObj> cmp = new Comparator<IInterNetLicenseObj>() {
			@Override
			public int compare( IInterNetLicenseObj lhs, IInterNetLicenseObj rhs ) {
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
		List<IInterNetLicenseObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IInterNetLicenseObj readLicenseByUNameIdx( ICFKeyHash256 TopDomainId,
		String Name )
	{
		return( readLicenseByUNameIdx( TopDomainId,
			Name,
			false ) );
	}

	@Override
	public IInterNetLicenseObj readLicenseByUNameIdx( ICFKeyHash256 TopDomainId,
		String Name, boolean forceRead )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< IInterNetLicenseByUNameIdxKey,
				IInterNetLicenseObj >();
		}
		IInterNetLicenseByUNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByUNameIdxKey();
		key.setRequiredTopDomainId( TopDomainId );
		key.setRequiredName( Name );
		IInterNetLicenseObj obj = null;
		if( ( ! forceRead ) && indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
		}
		else {
			IInterNetLicense rec = schema.getInterNetBackingStore().getTableLicense().readDerivedByUNameIdx( null,
				TopDomainId,
				Name );
			if( rec != null ) {
				obj = schema.getLicenseTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IInterNetLicenseObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetLicenseObj readCachedLicenseByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetLicenseObj obj = null;
		obj = readCachedLicense( Id );
		return( obj );
	}

	@Override
	public List<IInterNetLicenseObj> readCachedLicenseByLicnTenantIdx( ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "readCachedLicenseByLicnTenantIdx";
		IInterNetLicenseByLicnTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByLicnTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IInterNetLicenseObj> arrayList = new ArrayList<IInterNetLicenseObj>();
		if( indexByLicnTenantIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj> dict;
			if( indexByLicnTenantIdx.containsKey( key ) ) {
				dict = indexByLicnTenantIdx.get( key );
				int len = dict.size();
				IInterNetLicenseObj arr[] = new IInterNetLicenseObj[len];
				Iterator<IInterNetLicenseObj> valIter = dict.values().iterator();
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
			IInterNetLicenseObj obj;
			Iterator<IInterNetLicenseObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetLicenseObj> cmp = new Comparator<IInterNetLicenseObj>() {
			@Override
			public int compare( IInterNetLicenseObj lhs, IInterNetLicenseObj rhs ) {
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
	public List<IInterNetLicenseObj> readCachedLicenseByDomainIdx( ICFKeyHash256 TopDomainId )
	{
		final String S_ProcName = "readCachedLicenseByDomainIdx";
		IInterNetLicenseByDomainIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByDomainIdxKey();
		key.setRequiredTopDomainId( TopDomainId );
		ArrayList<IInterNetLicenseObj> arrayList = new ArrayList<IInterNetLicenseObj>();
		if( indexByDomainIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj> dict;
			if( indexByDomainIdx.containsKey( key ) ) {
				dict = indexByDomainIdx.get( key );
				int len = dict.size();
				IInterNetLicenseObj arr[] = new IInterNetLicenseObj[len];
				Iterator<IInterNetLicenseObj> valIter = dict.values().iterator();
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
			IInterNetLicenseObj obj;
			Iterator<IInterNetLicenseObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetLicenseObj> cmp = new Comparator<IInterNetLicenseObj>() {
			@Override
			public int compare( IInterNetLicenseObj lhs, IInterNetLicenseObj rhs ) {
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
	public IInterNetLicenseObj readCachedLicenseByUNameIdx( ICFKeyHash256 TopDomainId,
		String Name )
	{
		IInterNetLicenseObj obj = null;
		IInterNetLicenseByUNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByUNameIdxKey();
		key.setRequiredTopDomainId( TopDomainId );
		key.setRequiredName( Name );
		if( indexByUNameIdx != null ) {
			if( indexByUNameIdx.containsKey( key ) ) {
				obj = indexByUNameIdx.get( key );
			}
			else {
				Iterator<IInterNetLicenseObj> valIter = members.values().iterator();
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
			Iterator<IInterNetLicenseObj> valIter = members.values().iterator();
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
	public void deepDisposeLicenseByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetLicenseObj obj = readCachedLicenseByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeLicenseByLicnTenantIdx( ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "deepDisposeLicenseByLicnTenantIdx";
		IInterNetLicenseObj obj;
		List<IInterNetLicenseObj> arrayList = readCachedLicenseByLicnTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IInterNetLicenseObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeLicenseByDomainIdx( ICFKeyHash256 TopDomainId )
	{
		final String S_ProcName = "deepDisposeLicenseByDomainIdx";
		IInterNetLicenseObj obj;
		List<IInterNetLicenseObj> arrayList = readCachedLicenseByDomainIdx( TopDomainId );
		if( arrayList != null )  {
			Iterator<IInterNetLicenseObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeLicenseByUNameIdx( ICFKeyHash256 TopDomainId,
		String Name )
	{
		IInterNetLicenseObj obj = readCachedLicenseByUNameIdx( TopDomainId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetLicenseObj updateLicense( IInterNetLicenseObj Obj ) {
		IInterNetLicenseObj obj = Obj;
		schema.getInterNetBackingStore().getTableLicense().updateLicense( null,
			Obj.getLicenseRec() );
		obj = (IInterNetLicenseObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteLicense( IInterNetLicenseObj Obj ) {
		IInterNetLicenseObj obj = Obj;
		schema.getInterNetBackingStore().getTableLicense().deleteLicense( null,
			obj.getLicenseRec() );
		Obj.forget();
	}

	@Override
	public void deleteLicenseByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetLicenseObj obj = readLicense(Id);
		if( obj != null ) {
			IInterNetLicenseEditObj editObj = (IInterNetLicenseEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IInterNetLicenseEditObj)obj.beginEdit();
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
		deepDisposeLicenseByIdIdx( Id );
	}

	@Override
	public void deleteLicenseByLicnTenantIdx( ICFKeyHash256 TenantId )
	{
		IInterNetLicenseByLicnTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByLicnTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByLicnTenantIdx == null ) {
			indexByLicnTenantIdx = new HashMap< IInterNetLicenseByLicnTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetLicenseObj > >();
		}
		if( indexByLicnTenantIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj> dict = indexByLicnTenantIdx.get( key );
			schema.getInterNetBackingStore().getTableLicense().deleteLicenseByLicnTenantIdx( null,
				TenantId );
			Iterator<IInterNetLicenseObj> iter = dict.values().iterator();
			IInterNetLicenseObj obj;
			List<IInterNetLicenseObj> toForget = new LinkedList<IInterNetLicenseObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByLicnTenantIdx.remove( key );
		}
		else {
			schema.getInterNetBackingStore().getTableLicense().deleteLicenseByLicnTenantIdx( null,
				TenantId );
		}
		deepDisposeLicenseByLicnTenantIdx( TenantId );
	}

	@Override
	public void deleteLicenseByDomainIdx( ICFKeyHash256 TopDomainId )
	{
		IInterNetLicenseByDomainIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByDomainIdxKey();
		key.setRequiredTopDomainId( TopDomainId );
		if( indexByDomainIdx == null ) {
			indexByDomainIdx = new HashMap< IInterNetLicenseByDomainIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetLicenseObj > >();
		}
		if( indexByDomainIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetLicenseObj> dict = indexByDomainIdx.get( key );
			schema.getInterNetBackingStore().getTableLicense().deleteLicenseByDomainIdx( null,
				TopDomainId );
			Iterator<IInterNetLicenseObj> iter = dict.values().iterator();
			IInterNetLicenseObj obj;
			List<IInterNetLicenseObj> toForget = new LinkedList<IInterNetLicenseObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByDomainIdx.remove( key );
		}
		else {
			schema.getInterNetBackingStore().getTableLicense().deleteLicenseByDomainIdx( null,
				TopDomainId );
		}
		deepDisposeLicenseByDomainIdx( TopDomainId );
	}

	@Override
	public void deleteLicenseByUNameIdx( ICFKeyHash256 TopDomainId,
		String Name )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< IInterNetLicenseByUNameIdxKey,
				IInterNetLicenseObj >();
		}
		IInterNetLicenseByUNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryLicense().newByUNameIdxKey();
		key.setRequiredTopDomainId( TopDomainId );
		key.setRequiredName( Name );
		IInterNetLicenseObj obj = null;
		if( indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
			schema.getInterNetBackingStore().getTableLicense().deleteLicenseByUNameIdx( null,
				TopDomainId,
				Name );
			obj.forget();
		}
		else {
			schema.getInterNetBackingStore().getTableLicense().deleteLicenseByUNameIdx( null,
				TopDomainId,
				Name );
		}
		deepDisposeLicenseByUNameIdx( TopDomainId,
				Name );
	}
}