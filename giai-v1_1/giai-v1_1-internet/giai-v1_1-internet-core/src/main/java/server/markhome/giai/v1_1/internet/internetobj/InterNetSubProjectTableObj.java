// Description: Java 25 Table Object implementation for SubProject.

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

public class InterNetSubProjectTableObj
	implements IInterNetSubProjectTableObj
{
	protected IBusModelSchemaObj schema;
	protected static int runtimeClassCode = IInterNetSubProject.CLASS_CODE;
	protected static final int backingClassCode = IInterNetSubProject.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj> members;
	private Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj> allSubProject;
	private Map< IInterNetSubProjectByTenantIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj > > indexByTenantIdx;
	private Map< IInterNetSubProjectByTopProjectIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj > > indexByTopProjectIdx;
	private Map< IInterNetSubProjectByNameIdxKey,
		IInterNetSubProjectObj > indexByNameIdx;
	public static String TABLE_NAME = "SubProject";
	public static String TABLE_DBNAME = "sprjdef";

	public InterNetSubProjectTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj>();
		allSubProject = null;
		indexByTenantIdx = null;
		indexByTopProjectIdx = null;
		indexByNameIdx = null;
	}

	public InterNetSubProjectTableObj( IInterNetSchemaObj argSchema ) {
		schema = (IBusModelSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj>();
		allSubProject = null;
		indexByTenantIdx = null;
		indexByTopProjectIdx = null;
		indexByNameIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return InterNetSubProjectTableObj.getRuntimeClassCode();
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
			throw new CFArgumentUnderflowException(InterNetSubProjectTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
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
		allSubProject = null;
		indexByTenantIdx = null;
		indexByTopProjectIdx = null;
		indexByNameIdx = null;
		List<IInterNetSubProjectObj> toForget = new LinkedList<IInterNetSubProjectObj>();
		IInterNetSubProjectObj cur = null;
		Iterator<IInterNetSubProjectObj> iter = members.values().iterator();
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
	 *	InterNetSubProjectObj.
	 */
	@Override
	public IInterNetSubProjectObj newInstance() {
		IInterNetSubProjectObj inst = new InterNetSubProjectObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	InterNetSubProjectObj.
	 */
	@Override
	public IInterNetSubProjectEditObj newEditInstance( IInterNetSubProjectObj orig ) {
		IInterNetSubProjectEditObj edit = new InterNetSubProjectEditObj( orig );
		return( edit );
	}

	@Override
	public IInterNetSubProjectObj constructByClassCode( int backingClassCode ) {
		IInterNetSubProjectObj obj = null;
		if( backingClassCode == IInterNetSubProject.CLASS_CODE) {
			obj = ((IInterNetSchemaObj)schema).getSubProjectTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IInterNetSubProjectObj realiseSubProject( IInterNetSubProjectObj Obj ) {
		IInterNetSubProjectObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetSubProjectObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IInterNetSubProjectObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				IInterNetSubProjectByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByTopProjectIdx != null ) {
				IInterNetSubProjectByTopProjectIdxKey keyTopProjectIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByTopProjectIdxKey();
				keyTopProjectIdx.setRequiredTopProjectId( keepObj.getRequiredTopProjectId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj > mapTopProjectIdx = indexByTopProjectIdx.get( keyTopProjectIdx );
				if( mapTopProjectIdx != null ) {
					mapTopProjectIdx.remove( keepObj.getPKey() );
					if( mapTopProjectIdx.size() <= 0 ) {
						indexByTopProjectIdx.remove( keyTopProjectIdx );
					}
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetSubProjectByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByNameIdxKey();
				keyNameIdx.setRequiredTopProjectId( keepObj.getRequiredTopProjectId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.remove( keyNameIdx );
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				IInterNetSubProjectByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTopProjectIdx != null ) {
				IInterNetSubProjectByTopProjectIdxKey keyTopProjectIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByTopProjectIdxKey();
				keyTopProjectIdx.setRequiredTopProjectId( keepObj.getRequiredTopProjectId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj > mapTopProjectIdx = indexByTopProjectIdx.get( keyTopProjectIdx );
				if( mapTopProjectIdx != null ) {
					mapTopProjectIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetSubProjectByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByNameIdxKey();
				keyNameIdx.setRequiredTopProjectId( keepObj.getRequiredTopProjectId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

			if( allSubProject != null ) {
				allSubProject.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allSubProject != null ) {
				allSubProject.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				IInterNetSubProjectByTenantIdxKey keyTenantIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByTopProjectIdx != null ) {
				IInterNetSubProjectByTopProjectIdxKey keyTopProjectIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByTopProjectIdxKey();
				keyTopProjectIdx.setRequiredTopProjectId( keepObj.getRequiredTopProjectId() );
				Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj > mapTopProjectIdx = indexByTopProjectIdx.get( keyTopProjectIdx );
				if( mapTopProjectIdx != null ) {
					mapTopProjectIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNameIdx != null ) {
				IInterNetSubProjectByNameIdxKey keyNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByNameIdxKey();
				keyNameIdx.setRequiredTopProjectId( keepObj.getRequiredTopProjectId() );
				keyNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByNameIdx.put( keyNameIdx, keepObj );
			}

		}
		return( keepObj );
	}

	@Override
	public IInterNetSubProjectObj createSubProject( IInterNetSubProjectObj Obj ) {
		IInterNetSubProjectObj obj = Obj;
		IInterNetSubProject rec = obj.getSubProjectRec();
		schema.getInterNetBackingStore().getTableSubProject().createSubProject(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IInterNetSubProjectObj readSubProject( $implCommaIJavaOptAtomType$ pkey ) {
		return( readSubProject( pkey, false ) );
	}

	@Override
	public IInterNetSubProjectObj readSubProject( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IInterNetSubProjectObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IInterNetSubProject readRec = schema.getInterNetBackingStore().getTableSubProject().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getSubProjectTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IInterNetSubProjectObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetSubProjectObj readCachedSubProject( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetSubProjectObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeSubProject( IInterNetSubProjectObj obj )
	{
		final String S_ProcName = "InterNetSubProjectTableObj.reallyDeepDisposeSubProject() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetSubProjectObj existing = readCachedSubProject( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IInterNetSubProjectByTenantIdxKey keyTenantIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		IInterNetSubProjectByTopProjectIdxKey keyTopProjectIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByTopProjectIdxKey();
		keyTopProjectIdx.setRequiredTopProjectId( existing.getRequiredTopProjectId() );

		IInterNetSubProjectByNameIdxKey keyNameIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByNameIdxKey();
		keyNameIdx.setRequiredTopProjectId( existing.getRequiredTopProjectId() );
		keyNameIdx.setRequiredName( existing.getRequiredName() );


					schema.getMajorVersionTableObj().deepDisposeMajorVersionBySubProjectIdx( existing.getRequiredId() );

		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexByTopProjectIdx != null ) {
			if( indexByTopProjectIdx.containsKey( keyTopProjectIdx ) ) {
				indexByTopProjectIdx.get( keyTopProjectIdx ).remove( pkey );
				if( indexByTopProjectIdx.get( keyTopProjectIdx ).size() <= 0 ) {
					indexByTopProjectIdx.remove( keyTopProjectIdx );
				}
			}
		}

		if( indexByNameIdx != null ) {
			indexByNameIdx.remove( keyNameIdx );
		}


	}
	@Override
	public void deepDisposeSubProject( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetSubProjectObj obj = readCachedSubProject( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetSubProjectObj lockSubProject( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetSubProjectObj locked = null;
		IInterNetSubProject lockRec = schema.getInterNetBackingStore().getTableSubProject().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getSubProjectTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IInterNetSubProjectObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockSubProject", pkey );
		}
		return( locked );
	}

	@Override
	public List<IInterNetSubProjectObj> readAllSubProject() {
		return( readAllSubProject( false ) );
	}

	@Override
	public List<IInterNetSubProjectObj> readAllSubProject( boolean forceRead ) {
		final String S_ProcName = "readAllSubProject";
		if( ( allSubProject == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj> map = new HashMap<$implCommaIJavaOptAtomType$,IInterNetSubProjectObj>();
			allSubProject = map;
			IInterNetSubProject[] recList = schema.getInterNetBackingStore().getTableSubProject().readAllDerived( null );
			IInterNetSubProject rec;
			IInterNetSubProjectObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetSubProjectObj realised = (IInterNetSubProjectObj)obj.realise();
			}
		}
		int len = allSubProject.size();
		IInterNetSubProjectObj arr[] = new IInterNetSubProjectObj[len];
		Iterator<IInterNetSubProjectObj> valIter = allSubProject.values().iterator();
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
		ArrayList<IInterNetSubProjectObj> arrayList = new ArrayList<IInterNetSubProjectObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetSubProjectObj> cmp = new Comparator<IInterNetSubProjectObj>() {
			@Override
			public int compare( IInterNetSubProjectObj lhs, IInterNetSubProjectObj rhs ) {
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
		List<IInterNetSubProjectObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetSubProjectObj> readCachedAllSubProject() {
		final String S_ProcName = "readCachedAllSubProject";
		ArrayList<IInterNetSubProjectObj> arrayList = new ArrayList<IInterNetSubProjectObj>();
		if( allSubProject != null ) {
			int len = allSubProject.size();
			IInterNetSubProjectObj arr[] = new IInterNetSubProjectObj[len];
			Iterator<IInterNetSubProjectObj> valIter = allSubProject.values().iterator();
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
		Comparator<IInterNetSubProjectObj> cmp = new Comparator<IInterNetSubProjectObj>() {
			public int compare( IInterNetSubProjectObj lhs, IInterNetSubProjectObj rhs ) {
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
	public IInterNetSubProjectObj readSubProjectByIdIdx( ICFKeyHash256 Id )
	{
		return( readSubProjectByIdIdx( Id,
			false ) );
	}

	@Override
	public IInterNetSubProjectObj readSubProjectByIdIdx( ICFKeyHash256 Id, boolean forceRead )
	{
		IInterNetSubProjectObj obj = readSubProject( Id, forceRead );
		return( obj );
	}

	@Override
	public List<IInterNetSubProjectObj> readSubProjectByTenantIdx( ICFKeyHash256 TenantId )
	{
		return( readSubProjectByTenantIdx( TenantId,
			false ) );
	}

	@Override
	public List<IInterNetSubProjectObj> readSubProjectByTenantIdx( ICFKeyHash256 TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readSubProjectByTenantIdx";
		IInterNetSubProjectByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IInterNetSubProjectByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetSubProjectObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj>();
			IInterNetSubProjectObj obj;
			IInterNetSubProject[] recList = schema.getInterNetBackingStore().getTableSubProject().readDerivedByTenantIdx( null,
				TenantId );
			IInterNetSubProject rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSubProjectTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetSubProjectObj realised = (IInterNetSubProjectObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetSubProjectObj arr[] = new IInterNetSubProjectObj[len];
		Iterator<IInterNetSubProjectObj> valIter = dict.values().iterator();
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
		ArrayList<IInterNetSubProjectObj> arrayList = new ArrayList<IInterNetSubProjectObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetSubProjectObj> cmp = new Comparator<IInterNetSubProjectObj>() {
			@Override
			public int compare( IInterNetSubProjectObj lhs, IInterNetSubProjectObj rhs ) {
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
		List<IInterNetSubProjectObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetSubProjectObj> readSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId )
	{
		return( readSubProjectByTopProjectIdx( TopProjectId,
			false ) );
	}

	@Override
	public List<IInterNetSubProjectObj> readSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId,
		boolean forceRead )
	{
		final String S_ProcName = "readSubProjectByTopProjectIdx";
		IInterNetSubProjectByTopProjectIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByTopProjectIdxKey();
		key.setRequiredTopProjectId( TopProjectId );
		Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj> dict;
		if( indexByTopProjectIdx == null ) {
			indexByTopProjectIdx = new HashMap< IInterNetSubProjectByTopProjectIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetSubProjectObj > >();
		}
		if( ( ! forceRead ) && indexByTopProjectIdx.containsKey( key ) ) {
			dict = indexByTopProjectIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj>();
			IInterNetSubProjectObj obj;
			IInterNetSubProject[] recList = schema.getInterNetBackingStore().getTableSubProject().readDerivedByTopProjectIdx( null,
				TopProjectId );
			IInterNetSubProject rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getSubProjectTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetSubProjectObj realised = (IInterNetSubProjectObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTopProjectIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetSubProjectObj arr[] = new IInterNetSubProjectObj[len];
		Iterator<IInterNetSubProjectObj> valIter = dict.values().iterator();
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
		ArrayList<IInterNetSubProjectObj> arrayList = new ArrayList<IInterNetSubProjectObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetSubProjectObj> cmp = new Comparator<IInterNetSubProjectObj>() {
			@Override
			public int compare( IInterNetSubProjectObj lhs, IInterNetSubProjectObj rhs ) {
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
		List<IInterNetSubProjectObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IInterNetSubProjectObj readSubProjectByNameIdx( ICFKeyHash256 TopProjectId,
		String Name )
	{
		return( readSubProjectByNameIdx( TopProjectId,
			Name,
			false ) );
	}

	@Override
	public IInterNetSubProjectObj readSubProjectByNameIdx( ICFKeyHash256 TopProjectId,
		String Name, boolean forceRead )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IInterNetSubProjectByNameIdxKey,
				IInterNetSubProjectObj >();
		}
		IInterNetSubProjectByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByNameIdxKey();
		key.setRequiredTopProjectId( TopProjectId );
		key.setRequiredName( Name );
		IInterNetSubProjectObj obj = null;
		if( ( ! forceRead ) && indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
		}
		else {
			IInterNetSubProject rec = schema.getInterNetBackingStore().getTableSubProject().readDerivedByNameIdx( null,
				TopProjectId,
				Name );
			if( rec != null ) {
				obj = schema.getSubProjectTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IInterNetSubProjectObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetSubProjectObj readCachedSubProjectByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetSubProjectObj obj = null;
		obj = readCachedSubProject( Id );
		return( obj );
	}

	@Override
	public List<IInterNetSubProjectObj> readCachedSubProjectByTenantIdx( ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "readCachedSubProjectByTenantIdx";
		IInterNetSubProjectByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<IInterNetSubProjectObj> arrayList = new ArrayList<IInterNetSubProjectObj>();
		if( indexByTenantIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				IInterNetSubProjectObj arr[] = new IInterNetSubProjectObj[len];
				Iterator<IInterNetSubProjectObj> valIter = dict.values().iterator();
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
			IInterNetSubProjectObj obj;
			Iterator<IInterNetSubProjectObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetSubProjectObj> cmp = new Comparator<IInterNetSubProjectObj>() {
			@Override
			public int compare( IInterNetSubProjectObj lhs, IInterNetSubProjectObj rhs ) {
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
	public List<IInterNetSubProjectObj> readCachedSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId )
	{
		final String S_ProcName = "readCachedSubProjectByTopProjectIdx";
		IInterNetSubProjectByTopProjectIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByTopProjectIdxKey();
		key.setRequiredTopProjectId( TopProjectId );
		ArrayList<IInterNetSubProjectObj> arrayList = new ArrayList<IInterNetSubProjectObj>();
		if( indexByTopProjectIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj> dict;
			if( indexByTopProjectIdx.containsKey( key ) ) {
				dict = indexByTopProjectIdx.get( key );
				int len = dict.size();
				IInterNetSubProjectObj arr[] = new IInterNetSubProjectObj[len];
				Iterator<IInterNetSubProjectObj> valIter = dict.values().iterator();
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
			IInterNetSubProjectObj obj;
			Iterator<IInterNetSubProjectObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetSubProjectObj> cmp = new Comparator<IInterNetSubProjectObj>() {
			@Override
			public int compare( IInterNetSubProjectObj lhs, IInterNetSubProjectObj rhs ) {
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
	public IInterNetSubProjectObj readCachedSubProjectByNameIdx( ICFKeyHash256 TopProjectId,
		String Name )
	{
		IInterNetSubProjectObj obj = null;
		IInterNetSubProjectByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByNameIdxKey();
		key.setRequiredTopProjectId( TopProjectId );
		key.setRequiredName( Name );
		if( indexByNameIdx != null ) {
			if( indexByNameIdx.containsKey( key ) ) {
				obj = indexByNameIdx.get( key );
			}
			else {
				Iterator<IInterNetSubProjectObj> valIter = members.values().iterator();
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
			Iterator<IInterNetSubProjectObj> valIter = members.values().iterator();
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
	public void deepDisposeSubProjectByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetSubProjectObj obj = readCachedSubProjectByIdIdx( Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeSubProjectByTenantIdx( ICFKeyHash256 TenantId )
	{
		final String S_ProcName = "deepDisposeSubProjectByTenantIdx";
		IInterNetSubProjectObj obj;
		List<IInterNetSubProjectObj> arrayList = readCachedSubProjectByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<IInterNetSubProjectObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId )
	{
		final String S_ProcName = "deepDisposeSubProjectByTopProjectIdx";
		IInterNetSubProjectObj obj;
		List<IInterNetSubProjectObj> arrayList = readCachedSubProjectByTopProjectIdx( TopProjectId );
		if( arrayList != null )  {
			Iterator<IInterNetSubProjectObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public void deepDisposeSubProjectByNameIdx( ICFKeyHash256 TopProjectId,
		String Name )
	{
		IInterNetSubProjectObj obj = readCachedSubProjectByNameIdx( TopProjectId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetSubProjectObj updateSubProject( IInterNetSubProjectObj Obj ) {
		IInterNetSubProjectObj obj = Obj;
		schema.getInterNetBackingStore().getTableSubProject().updateSubProject( null,
			Obj.getSubProjectRec() );
		obj = (IInterNetSubProjectObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteSubProject( IInterNetSubProjectObj Obj ) {
		IInterNetSubProjectObj obj = Obj;
		schema.getInterNetBackingStore().getTableSubProject().deleteSubProject( null,
			obj.getSubProjectRec() );
		Obj.forget();
	}

	@Override
	public void deleteSubProjectByIdIdx( ICFKeyHash256 Id )
	{
		IInterNetSubProjectObj obj = readSubProject(Id);
		if( obj != null ) {
			IInterNetSubProjectEditObj editObj = (IInterNetSubProjectEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IInterNetSubProjectEditObj)obj.beginEdit();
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
		deepDisposeSubProjectByIdIdx( Id );
	}

	@Override
	public void deleteSubProjectByTenantIdx( ICFKeyHash256 TenantId )
	{
		IInterNetSubProjectByTenantIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< IInterNetSubProjectByTenantIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetSubProjectObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj> dict = indexByTenantIdx.get( key );
			schema.getInterNetBackingStore().getTableSubProject().deleteSubProjectByTenantIdx( null,
				TenantId );
			Iterator<IInterNetSubProjectObj> iter = dict.values().iterator();
			IInterNetSubProjectObj obj;
			List<IInterNetSubProjectObj> toForget = new LinkedList<IInterNetSubProjectObj>();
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
			schema.getInterNetBackingStore().getTableSubProject().deleteSubProjectByTenantIdx( null,
				TenantId );
		}
		deepDisposeSubProjectByTenantIdx( TenantId );
	}

	@Override
	public void deleteSubProjectByTopProjectIdx( ICFKeyHash256 TopProjectId )
	{
		IInterNetSubProjectByTopProjectIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByTopProjectIdxKey();
		key.setRequiredTopProjectId( TopProjectId );
		if( indexByTopProjectIdx == null ) {
			indexByTopProjectIdx = new HashMap< IInterNetSubProjectByTopProjectIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetSubProjectObj > >();
		}
		if( indexByTopProjectIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetSubProjectObj> dict = indexByTopProjectIdx.get( key );
			schema.getInterNetBackingStore().getTableSubProject().deleteSubProjectByTopProjectIdx( null,
				TopProjectId );
			Iterator<IInterNetSubProjectObj> iter = dict.values().iterator();
			IInterNetSubProjectObj obj;
			List<IInterNetSubProjectObj> toForget = new LinkedList<IInterNetSubProjectObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTopProjectIdx.remove( key );
		}
		else {
			schema.getInterNetBackingStore().getTableSubProject().deleteSubProjectByTopProjectIdx( null,
				TopProjectId );
		}
		deepDisposeSubProjectByTopProjectIdx( TopProjectId );
	}

	@Override
	public void deleteSubProjectByNameIdx( ICFKeyHash256 TopProjectId,
		String Name )
	{
		if( indexByNameIdx == null ) {
			indexByNameIdx = new HashMap< IInterNetSubProjectByNameIdxKey,
				IInterNetSubProjectObj >();
		}
		IInterNetSubProjectByNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactorySubProject().newByNameIdxKey();
		key.setRequiredTopProjectId( TopProjectId );
		key.setRequiredName( Name );
		IInterNetSubProjectObj obj = null;
		if( indexByNameIdx.containsKey( key ) ) {
			obj = indexByNameIdx.get( key );
			schema.getInterNetBackingStore().getTableSubProject().deleteSubProjectByNameIdx( null,
				TopProjectId,
				Name );
			obj.forget();
		}
		else {
			schema.getInterNetBackingStore().getTableSubProject().deleteSubProjectByNameIdx( null,
				TopProjectId,
				Name );
		}
		deepDisposeSubProjectByNameIdx( TopProjectId,
				Name );
	}
}